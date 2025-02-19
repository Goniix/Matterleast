package utils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class Paths {
    public static final String AUTH = "/auth";
    public static final String INDEX = "/index";
    public static final String LOGIN_JSP = "/WEB-INF/login.jsp";

    public static final String SIGNUP= "/signup";
    public static final String SIGNUP_JSP = "/WEB-INF/signup.jsp";

    public static void redirectTo(HttpServletRequest request, HttpServletResponse response, String path) throws IOException {
        String fullPath = request.getContextPath() + path;
        System.out.println("redirecting to " + fullPath);
        response.sendRedirect(fullPath);
    }

    public static void forwardTo(HttpServletRequest request, HttpServletResponse response, String path) throws IOException, ServletException {
        request.getRequestDispatcher(path).forward(request, response);
    }
}