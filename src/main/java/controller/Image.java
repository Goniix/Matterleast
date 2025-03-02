package controller;

import dao.MessageDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import utils.Paths;

import java.io.IOException;

@WebServlet(Paths.IMAGE)
public class Image extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (!Auth.checkSessionIsValid(session)) {
            Paths.redirectTo(req, resp, Paths.AUTH);
            return;
        }

        String imageId = req.getParameter("iid");
        byte[] imageData = MessageDAO.getImage(Integer.parseInt(imageId));
        String imageType = MessageDAO.getImageType(Integer.parseInt(imageId));
        resp.setContentType(imageType);
        resp.getOutputStream().write(imageData);
    }
}
