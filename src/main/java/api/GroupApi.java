package api;

import com.fasterxml.jackson.databind.ObjectMapper;
import controller.Auth;
import dao.GroupChatDAO;
import dao.MessageDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pojo.GroupChat;
import pojo.Message;
import pojo.User;

import java.io.IOException;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

@WebServlet("/api/*")
public class GroupApi extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String authorization = req.getHeader("Authorization");
        if (authorization == null || !authorization.startsWith("Basic")) {
            requestAuth(resp);
            return;
        }
        String token = authorization.substring("Basic".length()).trim();
        byte[] base64 = Base64.getDecoder().decode(token);
        String[] lm = (new String(base64)).split(":");
        String login = lm[0];
        String pwd = lm[1];

        User authUser = Auth.authCredentials(login, pwd);
        if (authUser == null) {
            requestAuth(resp);
            return;
        }
        String info = req.getPathInfo();
        String groupID = null;
        if (info != null && !info.isEmpty()) {
            String[] parts = info.split("/");
            if (parts.length == 2) {
                groupID = parts[1];
            }
            if (parts.length > 2) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }
        }

        if (groupID == null || groupID.isEmpty()) {
            List<GroupChat> groupChats = GroupChatDAO.getUserGroupChats(authUser.getUid());
            ObjectMapper mapper = new ObjectMapper();
            String jsonString = mapper.writeValueAsString(groupChats);
            resp.setContentType("application/json");
            resp.getWriter().write(jsonString);
            resp.setStatus(HttpServletResponse.SC_OK);
        } else {
            int gid;
            try {
                gid = Integer.parseInt(groupID);
            } catch (NumberFormatException e) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }
            if(!GroupChatDAO.userBelongsToGroupChat(authUser.getUid(), gid)) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
            GroupChat groupChat = GroupChatDAO.getGroupChat(gid);
            if (groupChat == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            List<Message> messages = MessageDAO.getAllGroupChatMessages(gid);
            ObjectMapper mapper = new ObjectMapper();
            String jsonString = mapper.writeValueAsString(messages);
            resp.setContentType("application/json");
            resp.getWriter().write(jsonString);
            resp.setStatus(HttpServletResponse.SC_OK);
        }

    }

    private void requestAuth(HttpServletResponse resp) throws IOException {
        resp.setHeader("WWW-Authenticate", "Basic realm='Please enter UID and password'");
        resp.sendError(HttpServletResponse.SC_UNAUTHORIZED);
    }
}
