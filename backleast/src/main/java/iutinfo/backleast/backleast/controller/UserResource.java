package iutinfo.backleast.backleast.controller;

import iutinfo.backleast.backleast.model.MLUser;
import iutinfo.backleast.backleast.model.MLUserDao;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/user/{uid}")
public class UserResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getUser(@PathParam("uid") String uid) {
//        if (Auth.isAuthenticated(request)) {

        MLUser user = MLUserDao.getMLUser(uid);
        if (user != null) {
            return Response.ok().entity(user).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
//        }
    }
}