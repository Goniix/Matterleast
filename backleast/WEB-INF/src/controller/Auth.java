package controller;

import dao.UserDao;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pojo.User;
import utils.Connector;
import utils.DS;
import utils.Paths;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet(Paths.AUTH)
public class Auth extends HttpServlet {

    public static final String SESSION_KEY = "login";

    public static boolean checkSessionIsValid(HttpSession session) {
        if (session == null)
            return false;
        User login = (User) session.getAttribute(SESSION_KEY);
        return login != null;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
//        RequestDispatcher rd = req.getRequestDispatcher("index.jsp");
//        rd.forward(req, resp);
        try(Connector con = new Connector("")) {

        } catch (DS.InvalidConnectionException e) {
        }

        out.println("TEST");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(true);
        if (!checkSessionIsValid(session)) {
            User userFromParameters = validateParameters(request);
            if (userFromParameters != null) {
                session.setAttribute(SESSION_KEY, userFromParameters);
                Paths.redirectTo(request, response, Paths.INDEX);
            }
            else {
                Paths.redirectTo(request, response, Paths.LOGIN);
            }
        }
        Paths.redirectTo(request, response, Paths.INDEX);
    }

    private User validateParameters(HttpServletRequest request) {
        String uid = request.getParameter("uid");
        String password = request.getParameter("password");
        try {
            User fetchedUser = UserDao.findById(uid);
            if (checkPassword(fetchedUser, password))
                return fetchedUser;
            else
                return null;
        } catch (SQLException e) {
            return null;
        }
    }

    private boolean checkPassword(User credentials, String password) {
        if (credentials == null)
            return false;
        return credentials.password().equals(password);
    }

    @Override
    public void destroy() {
        DS.savedsession.disconnect();
        super.destroy();
    }
}
