package controller;

import dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pojo.User;
import utils.Paths;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

@WebServlet(Paths.SIGNUP)
public class Signup extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Paths.forwardTo(req, resp, Paths.SIGNUP_JSP);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = new User(
                req.getParameter("uid"),
                req.getParameter("pseudo"),
                req.getParameter("email"),
                req.getParameter("password"));

        if (checkNewUserValidity(user)) {
            if (UserDao.addUser(user)) {
                try {
                    sendAutoRedirectToLoginForm(resp, user);
                    return;
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        //couldn't add user or redirect for some reason
        Paths.redirectTo(req, resp, Paths.SIGNUP);
    }

    private boolean checkNewUserValidity(User user) {
        try {
            User newUser = UserDao.findById(user.uid());
            if (newUser == null || newUser.anyFieldEmpty()) return false;
            if (newUser.password().length() < 8) return false;
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void sendAutoRedirectToLoginForm(HttpServletResponse resp, User user) throws IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html>");
        out.println("<body onload='document.forms[0].submit()'>");
        out.println("<form method='POST' action='/auth'>");
        out.println("<input type='hidden' name='uid' value='" + user.uid() + "'>");
        out.println("<input type='hidden' name='pseudo' value='" + user.pseudo() + "'>");
        out.println("<input type='hidden' name='email' value='" + user.email() + "'>");
        out.println("<input type='hidden' name='password' value='" + user.password() + "'>");
        out.println("</form>");
        out.println("</body>");
        out.println("</html>");
    }

}
