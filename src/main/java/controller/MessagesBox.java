package controller;

import dao.GroupChatDAO;
import dao.ImageDAO;
import dao.MessageDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import net.coobird.thumbnailator.Thumbnails;
import org.apache.commons.text.StringEscapeUtils;
import org.intellij.lang.annotations.Language;
import pojo.Image;
import pojo.Message;
import pojo.User;
import utils.Paths;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(Paths.MESSAGES_BOX)
@MultipartConfig
public class MessagesBox extends HttpServlet {

    private static final int maxImageSize = 800;

    public static String generateMessagesHTML(HttpServletRequest request, HttpSession session) {
        int gid = Integer.parseInt(request.getParameter("gid"));
        String authUserUid = Auth.getUserFromSession(session).getUid();
        MessageDAO.cleanMessages();
        List<Message> messages = MessageDAO.getAllGroupChatMessages(gid);

        StringBuilder resp = new StringBuilder();
        for (int i = 0; i < messages.size(); i++) {
            Message message = messages.get(i);
            boolean isLast = nextIsOthers(messages, i);
            resp.append(message.html(authUserUid, isLast));
        }

        if (messages.isEmpty()) {
            @Language("HTML") String emptyBoxMessage = "<p class='noMessagesTitle'>Ce fil est vide, vous devriez écrire quelque chose !</p>";
            resp.append(emptyBoxMessage);
        }

        return resp.toString();
    }

    private static boolean nextIsOthers(List<Message> messages, int mid) {
        String currentUid = messages.get(mid).getAuthorUid();
        return (mid + 1 == messages.size()) || (!currentUid.equals(messages.get(mid + 1).getAuthorUid()));
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        resp.setContentType("text/html");

        HttpSession session = req.getSession(false);
        if (!Auth.checkSessionIsValid(session)) {
            Paths.redirectTo(req, resp, Paths.AUTH);
            return;
        }

        String gidParam = req.getParameter("gid");
        if (gidParam == null || gidParam.isEmpty()) {
            Paths.forwardTo(req, resp, "/WEB-INF/no_thread.jsp");
            return;
        }
        int gid;
        try {
            gid = Integer.parseInt(gidParam);
        } catch (NumberFormatException e) {
            out.println("<h1>invalid gid</h1>");
            return;
        }

        User authUser = Auth.getUserFromSession(session);
        if (GroupChatDAO.userBelongsToGroupChat(authUser.getUid(), gid)) {
            Paths.forwardTo(req, resp, "/WEB-INF/message_box.jsp");
        } else {
            out.println("<h1>You are not allowed to see this group chat</h1>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String content = StringEscapeUtils.escapeHtml4(req.getParameter("message-content"));

        try {
            Integer gid = Integer.parseInt(req.getParameter("gid"));
            String authorUid = Auth.getUserFromSession(req.getSession()).getUid();

            Part imagePart = req.getPart("file-input");
            System.out.println("\n\nimagePart = " + imagePart + "\n\n");

            if (imagePart != null && imagePart.getSize() > 0) {

                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                Thumbnails.of(imagePart.getInputStream()).size(maxImageSize, maxImageSize).outputFormat("jpg").outputQuality(0.7).toOutputStream(outputStream);

                byte[] compressedImageData = outputStream.toByteArray();
                Image newImage = new Image(compressedImageData);
                Integer iid = ImageDAO.addPicture(newImage);
                imagePart.getInputStream().close();

                MessageDAO.addMessage(authorUid, gid, iid, content);
            } else {
                MessageDAO.addMessage(authorUid, gid, content);
            }

            Paths.redirectTo(req, resp, Paths.MESSAGES_BOX + "?gid=" + gid);
        } catch (NumberFormatException e) {
            Paths.redirectTo(req, resp, "/WEB-INF/no_thread.jsp");
        }

    }
}
