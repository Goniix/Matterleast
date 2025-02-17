package utils;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class Paths {
    public static final String AUTH = "/auth";
    public static final String INDEX = "/index";
    public static final String LOGINJSP = "WEB-INF/classes/views/login.jsp";

    public static void redirectTo(HttpServletRequest request, HttpServletResponse response, String path) throws IOException {
        String fullPath = request.getContextPath() + path;
        System.out.println("redirecting to " + fullPath);
        response.sendRedirect(fullPath);
    }
}