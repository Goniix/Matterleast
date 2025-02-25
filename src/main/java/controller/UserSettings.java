package controller;

import dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pojo.User;
import utils.Paths;

import java.io.IOException;

@WebServlet(Paths.USER_SETTINGS)
public class UserSettings extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (!Auth.checkSessionIsValid(session)) {
            Paths.redirectTo(req, resp, Paths.AUTH);
        }
        else {
            req.setAttribute("user", Auth.getUserFromSession(session));
            Paths.forwardTo(req, resp, "/WEB-INF/user_settings.jsp");
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (!Auth.checkSessionIsValid(session)) {
            Paths.redirectTo(req, resp, Paths.AUTH);
        }
        else {
            String newUid = req.getParameter("uid");
            String newPseudo = req.getParameter("pseudo");
            String newEmail = req.getParameter("email");
            String newPassword = req.getParameter("password");
            UserDao.ModifyUser(Auth.getUserFromSession(session).getUid(), newUid, newPseudo, newEmail, newPassword);
            User updatedUser = UserDao.findById(newUid);
            Auth.updateUserFromSession(req.getSession(), updatedUser);
            Paths.redirectTo(req, resp, Paths.USER_SETTINGS);
        }
    }
}
