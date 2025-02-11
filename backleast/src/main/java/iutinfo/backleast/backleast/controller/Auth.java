package iutinfo.backleast.backleast.controller;

import iutinfo.backleast.backleast.model.User;
import iutinfo.backleast.backleast.utils.JwtUtils;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.io.IOException;
@Path("/auth")
public class Auth {

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(User credentials) {
        if (isValid(credentials)) {
            String token = JwtUtils.generateToken(credentials.uid(), "user");
            return Response.ok(token).build();
        } else {
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
    }

    private boolean isValid(User credentials) {
        // Implement validation logic
        return "admin".equals(credentials.uid()) && "password".equals(credentials.password());
    }

}
