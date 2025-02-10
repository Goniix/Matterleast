package iutinfo.backleast.backleast.controller;

import iutinfo.backleast.backleast.model.User;
import iutinfo.backleast.backleast.model.UserDao;
import jakarta.ws.rs.*;

@Path("/user/{uid}")
public class UserResource {

    @GET
    @Produces("application/json")
    public String getUser(@PathParam("uid") String uid) {
        User test = UserDao.getUser(uid);
        if (test != null) {return test.toString();}
        return null;
    }
}