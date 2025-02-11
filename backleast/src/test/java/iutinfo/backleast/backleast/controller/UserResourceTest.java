package iutinfo.backleast.backleast.controller;

import iutinfo.backleast.backleast.model.MLUser;
import iutinfo.backleast.backleast.model.MLUserDao;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.Response;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserResourceTest extends JerseyTest {
    @Override
    protected Application configure() {
        return new ResourceConfig(UserResource.class);
    }

    @Test
    public void testGetUser(){
        MLUser anyUserFromDAO = MLUserDao.TESTONLYgetAnyMLUser();
        assertNotNull(anyUserFromDAO);
        Response response = target("/user/"+anyUserFromDAO.uid()).request().get();
        MLUser mlUser = response.readEntity(MLUser.class);
        assertEquals(anyUserFromDAO.uid(), mlUser.uid());
    }
}