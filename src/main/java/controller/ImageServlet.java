package controller;

import dao.ImageDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pojo.Image;
import pojo.User;
import utils.Paths;

import java.io.IOException;

@WebServlet(Paths.IMAGE)
public class ImageServlet extends HttpServlet {

    public static final String image_type = "image/jpg";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        int imageId = Integer.parseInt(req.getParameter("iid"));

        HttpSession session = req.getSession(false);
        if (!Auth.checkSessionIsValid(session)) {
            Paths.redirectTo(req, resp, Paths.AUTH);
            return;
        }

        User currentUser = Auth.getUserFromSession(session);
        if (currentUser == null || !ImageDAO.userCanSeeImage(imageId, currentUser.getUid())) {
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED, "User unauthorized to view image");
            return;
        }

        Image image = ImageDAO.getImage(imageId);
        resp.setContentType(image_type);
        resp.getOutputStream().write(image.getData());
    }

}
