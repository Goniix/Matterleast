package controller;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pojo.User;
import utils.Paths;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(Paths.SIGNUP)
public class Signup extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Paths.forwardTo(req, resp, "/WEB-INF/signup.jsp");
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		User user = new User(req.getParameter("uid"), req.getParameter("pseudo"), req.getParameter("email"), req.getParameter("password"), 1);

		try {
			if (checkNewUserValidity(user)) {
				if (UserDAO.addUser(user)) {
					Paths.redirectTo(req, resp, Paths.INDEX);
				}
				else {
					throw new Exception("DAO failed");
				}
			}
		} catch (Exception e) {
			Paths.redirectTo(req, resp, Paths.SIGNUP + "?alert='" + e.getMessage() + "'");
		}

	}

	private boolean checkNewUserValidity(User user) throws Exception {
		User existing = UserDAO.findById(user.getUid());
		if (existing != null) {
			throw new IOException("This uid already taken");
		}
		if (user.anyFieldEmpty()) {
			throw new IOException("Empty field");
		}
		if (user.getPassword().length() < 8) {
			throw new IOException("Password too short");
		}
		return true;
	}
}
