package controller;

import dao.GroupChatDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pojo.GroupChat;
import pojo.User;
import utils.Paths;

import java.io.IOException;

@WebServlet(Paths.MEMBERLIST)
public class MemberList extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		User authUser = Auth.getUserFromSession(req.getSession(false));
		String type = req.getParameter("type");
		String chosenUid = req.getParameter("user");
		int groupId;
		GroupChat groupChat;
		try {
			groupId = Integer.parseInt(req.getParameter("group"));
			groupChat = GroupChatDAO.getGroupChat(groupId);
		} catch (NumberFormatException e) {
			System.out.println("Invalid group id, is user trying to messup with us?");
			Paths.redirectTo(req, resp, Paths.INDEX);
			return;
		}

		if (groupChat == null) {
			System.out.println("Invalid group id, group not found");
			Paths.redirectTo(req, resp, Paths.INDEX);
			return;
		}

		if (groupChat.getOwnerUid().equals(authUser.getUid()) || authUser.getUid().equals(chosenUid)) {
			switch (type) {
				case "add":
					GroupChatDAO.addUserToGroupChat(chosenUid, groupId);
					System.out.println("added user from groupchat");
					break;

				case "remove":
					if (GroupChatDAO.removeFromGroupChat(chosenUid, groupId))
						System.out.println("removed user from groupchat");
					break;
				default:
					System.out.println("invalid action, what is the user doing ?");
					break;
			}
		}
		else {
			System.out.println("Unauthorized access");
		}
		if (authUser.getUid().equals(chosenUid)) {
			Paths.redirectTo(req, resp, Paths.INDEX);
		}
		Paths.redirectTo(req, resp, Paths.INDEX + "?gid=" + groupId);
	}
}
