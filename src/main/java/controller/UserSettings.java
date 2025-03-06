package controller;

import dao.ImageDAO;
import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import net.coobird.thumbnailator.Thumbnails;
import pojo.Image;
import pojo.User;
import utils.Paths;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static dao.ImageDAO.deleteCurrentPP;

@MultipartConfig

@WebServlet(Paths.USER_SETTINGS)
public class UserSettings extends HttpServlet {

    public static int maxPPSize = 200;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (!Auth.checkSessionIsValid(session)) {
            Paths.redirectTo(req, resp, Paths.AUTH);
        }
        else {
            String newUid = req.getParameter("uid");
            String newPseudo = req.getParameter("pseudo");
            String newEmail = req.getParameter("email");
            String newPassword = req.getParameter("password");

            Part imagePart = req.getPart("user-image");
            if (imagePart != null && imagePart.getSize() > 0) {

                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                Thumbnails.of(imagePart.getInputStream())
                        .size(maxPPSize, maxPPSize)
                        .outputFormat("jpg")
                        .outputQuality(0.7)
                        .toOutputStream(outputStream);

                byte[] compressedImageData = outputStream.toByteArray();
                Image newImage = new Image(compressedImageData);
                int newIID = ImageDAO.addPicture(newImage);
                UserDAO.modifyUser(Auth.getUserFromSession(session).getUid(), newUid, newPseudo, newEmail, newPassword, newIID);
            }else{
                UserDAO.modifyUser(Auth.getUserFromSession(session).getUid(), newUid, newPseudo, newEmail, newPassword);
            }
            User updatedUser = UserDAO.findById(newUid);
            Auth.setUserFromSession(req.getSession(), updatedUser);
            Paths.redirectTo(req, resp, Paths.INDEX);
        }
    }
}
