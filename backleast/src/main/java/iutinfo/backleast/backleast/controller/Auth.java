package iutinfo.backleast.backleast.controller;

import iutinfo.backleast.backleast.pojo.User;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/auth")
public class Auth {

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(User credentials) {
        if (isValid(credentials)) {
//            String token = JwtUtils.generateToken(credentials.uid(), "user");
            String token = "TODO IMPLEMENT";
            return Response.ok(token).build();
        } else {
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
    }

    private boolean isValid(User credentials) {
        //TODO Implement validation logic
        return "admin".equals(credentials.uid()) && "password".equals(credentials.password());
    }


}
