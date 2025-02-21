package controller;

import dao.GroupChatDAO;
import dao.MessageDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.intellij.lang.annotations.Language;
import pojo.Message;
import pojo.User;
import utils.Paths;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(Paths.MESSAGES_BOX)
public class MessagesBox extends HttpServlet {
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
            out.println("<h1>You need to select a group</h1>");
            return;
        }
        int gid;
        try {
            gid = Integer.parseInt(gidParam);
        } catch (NumberFormatException e) {
            out.println("<h1>invalid gid</h1>");
            return;
        }

        User user = Auth.getUserFromSession(session);
        if (GroupChatDAO.userBelongsToGroupChat(user.getUid(), gid)) {
            List<Message> messages = MessageDAO.getAllGroupChatMessages(gid);
            for (Message message : messages) {
                out.println(message.html());
            }
        }
        @Language("html") String inputBar = """
                <div class="inputBar">
                    <form action="/backleast/%s" method='post' id='inputBar'>
                        <input type='text' name='message-content'>
                        <button type="submit" class="pure-button pure-button-primary">Send</button>
                    </form>
                </div>
                """;
        out.println(inputBar.formatted(Paths.MESSAGES_BOX));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String content = req.getParameter("message-content");
        System.out.println("Got message content: " + content);
    }
}
