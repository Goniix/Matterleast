package iutinfo.backleast.backleast.controller;

import iutinfo.backleast.backleast.model.MLUser;
import iutinfo.backleast.backleast.model.MLUserDao;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.sql.SQLException;

@Path("/user/{uid}")
public class UserResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getUser(@PathParam("uid") String uid) {
        try{
            MLUser user = MLUserDao.getMLUser(uid);
            return Response.ok().entity(user).build();
        }catch (SQLException e){
            return buildErrorResponse(e.getMessage());
        }
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createUser(MLUser user) {
        try{
            MLUserDao.addMLUser(user);
            return Response.ok().entity(user).build();
        }catch (SQLException e) {
            return buildErrorResponse(e.getMessage());
        }
    }

    private Response buildErrorResponse(String message) {
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(message).build();
    }
}