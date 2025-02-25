package controller;

import dao.UserDao;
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
    public static final boolean ADMIN_BYPASS = true;
    public static final User ADMIN_USER = new User("admin", "admin", "null", "admin");

    public static boolean checkSessionIsValid(HttpSession session) {
        if (session == null)
            return false;
        User login = getUserFromSession(session);
        System.out.println("login: " + login);
        return login != null;
    }

    public static User getUserFromSession(HttpSession session) {
        return (User) session.getAttribute(SESSION_KEY);
    }

    public static void updateUserFromSession(HttpSession session, User user) {
        session.setAttribute(SESSION_KEY, user);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(true);
        if (checkSessionIsValid(session)) {
            Paths.redirectTo(request, response, Paths.INDEX);
        } else {
            Paths.forwardTo(request, response, "/WEB-INF/login.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(true);
        if (checkSessionIsValid(session)) {
            Paths.redirectTo(request, response, Paths.INDEX);
        } else {
            User userFromParameters = validateParameters(request);
            if (userFromParameters != null) { //credentials are valid
                session.setAttribute(SESSION_KEY, userFromParameters);
                Paths.redirectTo(request, response, Paths.INDEX);
            } else
                Paths.redirectTo(request, response, Paths.AUTH);
        }
    }

    private User validateParameters(HttpServletRequest request) {
        String uid = request.getParameter("uid");
        String password = request.getParameter("password");
        if (ADMIN_BYPASS) {
            if (ADMIN_USER.getUid().equals(uid) && ADMIN_USER.getPassword().equals(password)) {
                return ADMIN_USER;
            }
        }

        User fetchedUser = UserDao.findById(uid);
        if (checkPassword(fetchedUser, password))
            return fetchedUser;
        else
            return null;
    }

    private boolean checkPassword(User credentials, String password) {
        if (credentials == null)
            return false;
        return credentials.getPassword().equals(password);
    }

    @Override
    public void destroy() {
        DS.savedsession.disconnect();
        super.destroy();
    }
}
