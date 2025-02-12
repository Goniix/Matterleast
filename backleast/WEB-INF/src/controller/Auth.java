package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.core.Response;
import pojo.User;

import java.io.IOException;

@WebServlet("/auth")
public class Auth extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
//        if (isValid(wcredentials)) {
////            String token = JwtUtils.generateToken(credentials.uid(), "user");
//            String token = "TODO IMPLEMENT";
//            return Response.ok(token).build();
//        } else {
//            return Response.status(Response.Status.UNAUTHORIZED).build();
//        }
    }

    private boolean isValid(User credentials) {
        //TODO Implement validation logic
        return "admin".equals(credentials.uid()) && "password".equals(credentials.password());
    }


}
