package controller;

import dao.ImageDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pojo.User;
import utils.Paths;

import java.io.IOException;

@WebServlet(Paths.IMAGE)
public class Image extends HttpServlet {

    public static final String image_type = "image/jpg";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        int imageId = Integer.parseInt(req.getParameter("iid"));

        HttpSession session = req.getSession(false);
        User currentUser = Auth.getUserFromSession(session);
        if (!Auth.checkSessionIsValid(session) || currentUser == null || ImageDAO.userCanSeeImage(imageId, currentUser.getUid())) {
            Paths.redirectTo(req, resp, Paths.AUTH);
            return;
        }

        byte[] imageData = ImageDAO.getImage(imageId);
        resp.setContentType(image_type);
        resp.getOutputStream().write(imageData);
    }

}
