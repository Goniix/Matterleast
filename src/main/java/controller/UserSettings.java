package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utils.Paths;

import java.io.IOException;

@WebServlet(Paths.USER_SETTINGS)
public class UserSettings extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Paths.forwardTo(req, resp, "/WEB-INF/user_settings.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Paths.forwardTo(req, resp, Paths.USER_SETTINGS);
    }
}
