package controller;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pojo.User;
import utils.Paths;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(Paths.SIGNUP)
public class Signup extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Paths.forwardTo(req, resp, "/WEB-INF/signup.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = new User(
                req.getParameter("uid"),
                req.getParameter("pseudo"),
                req.getParameter("email"),
                req.getParameter("password"),
                1);

        System.out.println("Got user from form : "+ user);
        if (checkNewUserValidity(user)) {
            if (UserDAO.addUser(user)) {
                Paths.redirectTo(req, resp, Paths.INDEX);
                return;
            }
            else {
                System.out.println("DAO failed");
            }
        }
        else {
            System.out.println("invalid new user");
        }
        //couldn't add user or redirect for some reason
        Paths.redirectTo(req, resp, Paths.SIGNUP);
    }

    private boolean checkNewUserValidity(User user) {
        try {
            User existing = UserDAO.findById(user.getUid());
            if (existing != null) return false;
            if (user.anyFieldEmpty()) return false;
            if (user.getPassword().length() < 8) return false;
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
