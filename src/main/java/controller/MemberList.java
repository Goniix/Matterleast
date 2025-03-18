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
		if (Auth.authIfInvalid(req, resp))
			return;

		User authUser = Auth.getUserFromSession(req.getSession(false));
		String type = req.getParameter("type");
		String chosenUid = req.getParameter("user");
		int groupId;
		GroupChat groupChat;

		try {
			groupId = Integer.parseInt(req.getParameter("group"));
			groupChat = GroupChatDAO.getGroupChat(groupId);
		} catch (NumberFormatException e) {
			Paths.redirectTo(req, resp, Paths.INDEX + "?alert='Invalid group id, is user trying to messup with us?");
			return;
		}

		if (groupChat == null) {
			Paths.redirectTo(req, resp, Paths.INDEX + "?alert='Invalid group id, group not found'");
			return;
		}

		if (groupChat.getIsDM()) {
			Paths.redirectTo(req, resp, Paths.INDEX + "?alert='Cannot modify this group'");
			return;
		}

		if (groupChat.getOwnerUid().equals(authUser.getUid())) {
			String alert = "Invalid action";
			switch (type) {
				case "add":
					if (GroupChatDAO.addUserToGroupChat(chosenUid, groupId)) {
						alert = "Added to group";
					}
					else {
						alert = "Already in group";
					}
					break;

				case "remove":
					if (GroupChatDAO.removeFromGroupChat(chosenUid, groupId))
						alert = "Removed from group";
					break;
			}
			Paths.redirectTo(req, resp, Paths.INDEX + "?gid=" + groupId + "&alert='" + alert + "'");
			return;
		}

		if (authUser.getUid().equals(chosenUid) && type.equals("remove")) {
			String alert;
			if (GroupChatDAO.removeFromGroupChat(chosenUid, groupId))
				alert = "self removed user from groupchat";
			else
				alert = "couldn't self remove user from groupchat";
			Paths.redirectTo(req, resp, Paths.INDEX + "?alert='" + alert + "'");
			return;
		}

		Paths.redirectTo(req, resp, Paths.INDEX + "?alert='Unauthorized access'");

	}
}
