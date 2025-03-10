package utils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class Paths {
    public static final String AUTH = "/auth";
    public static final String INDEX = "/index";
    public static final String SIGNUP= "/signup";
    public static final String MESSAGES_BOX = "/messages_box";
    public static final String LOGOUT = "/logout";
    public static final String USER_SETTINGS = "/user_settings";
    public static final String IMAGE = "/image";
    public static final String LIKE = "/like";
    public static final String MEMBERLIST = "/memberList";


    public static void redirectTo(HttpServletRequest request, HttpServletResponse response, String path) throws IOException {
        String fullPath = request.getContextPath() + path;
        System.out.println("redirecting to " + fullPath);
        response.sendRedirect(fullPath);
    }

    public static void forwardTo(HttpServletRequest request, HttpServletResponse response, String path) throws IOException, ServletException {
        request.getRequestDispatcher(path).forward(request, response);
    }
}