package controller;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pojo.User;
import utils.DS;
import utils.Paths;

import java.io.IOException;

@WebServlet(Paths.AUTH)
public class Auth extends HttpServlet {

    public static final String SESSION_KEY = "login";

    public static boolean checkSessionIsValid(HttpSession session) {
        if (session == null)
            return false;
        User login = getUserFromSession(session);
        return login != null;
    }

    public static User getUserFromSession(HttpSession session) {
        return (User) session.getAttribute(SESSION_KEY);
    }

    public static void setUserFromSession(HttpSession session, User user) {
        session.setAttribute(SESSION_KEY, user);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(true);
        if (checkSessionIsValid(session)) {
            Paths.redirectTo(req, resp, Paths.INDEX);
        } else {
            Paths.forwardTo(req, resp, "/WEB-INF/login.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(true);
        if (checkSessionIsValid(session)) {
            Paths.redirectTo(req, resp, Paths.INDEX);
        } else {
            User userFromParameters = validateParameters(req);
            if (userFromParameters != null) { //credentials are valid
                session.setAttribute(SESSION_KEY, userFromParameters);
                Paths.redirectTo(req, resp, Paths.INDEX);
            } else
                Paths.redirectTo(req, resp, Paths.AUTH+"?alert='Wrong password or uid'");
        }
    }

    private static User validateParameters(HttpServletRequest request) {
        String uid = request.getParameter("uid");
        String password = request.getParameter("password");
        return authCredentials(uid, password);
    }

    public static User authCredentials(String login, String password) {
        User credentials = UserDAO.findById(login);
        if (credentials == null || credentials.getPassword() == null || !credentials.getPassword().equals(password)){
            return null;
        }
        else
            return credentials;
    }

    public static boolean validateSession(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (!Auth.checkSessionIsValid(session)) {
            Paths.redirectTo(req, resp, Paths.AUTH);
            return false;
        }
        return true;
    }

    @Override
    public void destroy() {
        DS.savedsession.disconnect();
        super.destroy();
    }
}
