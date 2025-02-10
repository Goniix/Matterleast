package iutinfo.backleast.backleast.controller;

import iutinfo.backleast.backleast.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
@WebServlet("/auth")
public class Auth extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        if(isLoginSessionValid(req)){
            User user = (User) req.getSession().getAttribute("user");
            resp.getWriter().write(user.toString());
        }
        else resp.getWriter().write("null");
        //TODO implement json response for error (json-object binder with "result" -> result code, and field and "response" -> json object)
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doPost(req, resp);
    }

    private boolean isLoginSessionValid(HttpServletRequest req){
        HttpSession session = req.getSession(false);
        if(session == null) return false;
        if(session.getAttribute("user") == null) return false;
        return session.getAttribute("user") instanceof User;
    }
}
