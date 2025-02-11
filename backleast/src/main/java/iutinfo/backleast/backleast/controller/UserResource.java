package iutinfo.backleast.backleast.controller;

import iutinfo.backleast.backleast.model.User;
import iutinfo.backleast.backleast.model.UserDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;

@Path("/user/{uid}")
public class UserResource {

    @GET
    @Produces("application/json")
    public String getUser(@PathParam("uid") String uid) {
//        if (Auth.isAuthenticated(request)) {

            User test = UserDao.getUser(uid);
            if (test != null) {
                return test.toString();
            }
//        }
        return null;
    }
}