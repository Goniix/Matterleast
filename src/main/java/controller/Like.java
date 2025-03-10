package controller;

import dao.MessageDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pojo.User;
import utils.Paths;

import java.io.IOException;

@WebServlet(Paths.LIKE)
public class Like extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (!Auth.checkSessionIsValid(session)) {
            Paths.redirectTo(req, resp, Paths.AUTH);
            return;
        }

        User currentUser = Auth.getUserFromSession(session);
        int mid = Integer.parseInt(req.getParameter("mid"));
        if (currentUser == null || !MessageDAO.userCanSeeMessage(currentUser.getUid(), mid)) {
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED, "User unauthorized to like message");
            return;
        }

        if (MessageDAO.userHasLikedMessage(currentUser.getUid(), mid)) {
            MessageDAO.unlikeMessage(currentUser.getUid(), mid);
        } else {
            MessageDAO.likeMessage(currentUser.getUid(), mid);
        }

        Paths.redirectTo(req, resp, Paths.MESSAGES_BOX+"?gid="+req.getParameter("gid"));
    }
}
