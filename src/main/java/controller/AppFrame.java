package controller;

import dao.GroupChatDAO;
import dao.ImageDAO;
import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import net.coobird.thumbnailator.Thumbnails;
import org.intellij.lang.annotations.Language;
import pojo.GroupChat;
import pojo.Image;
import pojo.User;
import utils.Paths;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static controller.UserSettings.maxPPSize;

@MultipartConfig

@WebServlet(Paths.INDEX)
public class AppFrame extends HttpServlet {
	public static String getGroupChatsHTML(HttpServletRequest req) {
		User user = Auth.getUserFromSession(req.getSession(false));
		String html = "";

		List<GroupChat> usersGroups = GroupChatDAO.getUserGroupChats(user.getUid());
		if (usersGroups != null) {
			for (GroupChat groupChat : usersGroups) {
				String imageUrl = req.getContextPath() + Paths.IMAGE + "?iid=" + groupChat.getiid();
				html += "<a href='" + req.getContextPath() + Paths.INDEX + "?gid=" + groupChat.getGid() + "' class='btn contact-container round-box highlight-hover'>";
				html += "<img src='" + imageUrl + "'/>";
				html += "<p class='contact-name'>" + groupChat.getGroupName() + "</p>";
				html += "</a>";
			}
		}
		else {
			System.out.println("Couldn't fetch " + user.getUid() + " groupChats");
			return "FETCH_ERROR";
		}
		return html;
	}

	public static String getFriendsHTML(HttpServletRequest req) {
		String html = "";

		User user = Auth.getUserFromSession(req.getSession(false));
		List<User> friends = UserDAO.getAllFriends(user.getUid());
		if (friends != null) {
			for (User friend : friends) {
				String imageUrl = req.getContextPath() + Paths.IMAGE + "?iid=" + friend.getIid();

				GroupChat dm = AppFrame.getDm(user.getUid(), friend.getUid());
				html += "<a href='" + req.getContextPath() + Paths.INDEX + "?gid=" + dm.getGid() + "' class='btn contact-container round-box highlight-hover'>";
				html += "<img src='" + imageUrl + "'/>";
				html += "<p class='contact-name'>" + friend.getPseudo() + "</p>";
				html += "</a>";
			}
		}
		else {
			System.out.println("Couldn't fetch " + user.getUid() + " friends");
			return "FETCH_ERROR";
		}
		return html;
	}

	private static GroupChat getDm(String uid1, String uid2) {
		GroupChat dm = GroupChatDAO.getDm(uid1, uid2);
		if (dm == null) {
			int newDmId = GroupChatDAO.addGroupChat(new GroupChat(-1, uid1, 1, "DM" + uid1 + uid2, true));
			GroupChatDAO.addUserToGroupChat(uid1, newDmId);
			GroupChatDAO.addUserToGroupChat(uid2, newDmId);
			dm = GroupChatDAO.getDm(uid1, uid2);
		}
		return dm;
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		if (!Auth.checkSessionIsValid(session)) {
			Paths.redirectTo(req, resp, Paths.AUTH);
		}
		else {
			User user = Auth.getUserFromSession(session);
			setGname(req, user);
			req.setAttribute("user", user);
			Paths.forwardTo(req, resp, "/WEB-INF/app.jsp");
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		if (!Auth.checkSessionIsValid(session)) {
			Paths.redirectTo(req, resp, Paths.AUTH);
			return;
		}

		User authUser = Auth.getUserFromSession(session);
		String type = req.getParameter("type");
		String groupName = req.getParameter("group-name");

		if (type != null) {

			switch (type) {
				case "group":
					if (groupName == null) {
						System.out.println("groupName is null");
						Paths.redirectTo(req, resp, Paths.INDEX);
						return;
					}
					System.out.println("Adding to group");
					int groupId;
					try {
						groupId = Integer.parseInt(req.getParameter("index"));
					} catch (
							NumberFormatException e) {
						System.out.println("Couldn't add/edit group : " + e.getMessage());
						Paths.redirectTo(req, resp, Paths.INDEX);
						return;
					}
					int iid = 1;
					Part imagePart = req.getPart("group-image");
					if (imagePart != null && imagePart.getSize() > 0) {
						ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
						Thumbnails.of(imagePart.getInputStream()).size(maxPPSize, maxPPSize).outputFormat("jpg").outputQuality(0.7).toOutputStream(outputStream);

						byte[] compressedImageData = outputStream.toByteArray();
						Image newImage = new Image(compressedImageData);
						iid = ImageDAO.addPicture(newImage);
					}
					GroupChat newGroup = new GroupChat(groupId, authUser.getUid(), iid, groupName, false);
					if (groupId == -1) {
						System.out.println("Creating new group");
						int gid = GroupChatDAO.addGroupChat(newGroup);
						GroupChatDAO.addUserToGroupChat(authUser.getUid(), gid);
					}
					else {
						System.out.println("updating existing group");
						GroupChatDAO.updateGroupChat(newGroup, authUser.getUid());
					}
					break;
				case "friend":
					System.out.println("Adding friend");
					String friendUid = req.getParameter("friend-uid");
					if (UserDAO.areFriends(authUser.getUid(), friendUid)) {
						UserDAO.unFriend(authUser.getUid(), friendUid);
						Paths.redirectTo(req, resp, Paths.INDEX);
					}
					else {
						UserDAO.addFriend(authUser.getUid(), friendUid);
						Paths.redirectTo(req, resp, Paths.INDEX + "?gid=" + getDm(authUser.getUid(), friendUid).getGid());
					}
					return;
				default:
					System.out.println("INVALID TYPE");
					break;
			}
        /*
        TODO check discord
        params:
        - type -> "group" ou "friend" en fonction du type de form envoyé
        - index ->
            - pour les groupes : -1 pour ajouter un nouveau groupe, un index >= 0 pour modifier un groupe existant (vérifier si l'user est bien l'owner du groupe
            - pour les amis : un uid, ajoute en amis si pas déjà amis, sinon l'enlève
        - group-image -> l'image du groupe
         */
		}
		Paths.redirectTo(req, resp, Paths.INDEX);
	}

	private void setGname(HttpServletRequest req, User user) {
		String gidFromParam = req.getParameter("gid");
		if (gidFromParam != null && !gidFromParam.isEmpty()) {
			try {
				GroupChat group = GroupChatDAO.getGroupChat(Integer.parseInt(gidFromParam));
				if (group == null) {
					throw new Exception("Couldn't get group chat, not found");
				}
				else {
					req.setAttribute("group", group);
					if (group.getIsDM()) {
						User other = GroupChatDAO.getDmOtherUser(user.getUid(), group.getGid());
						if (other == null) {
							System.out.println("UUUUUH THAT AINT NORMAL Couldn't get group chat other, not found");
						}
						else
							req.setAttribute("friend", other);
					}
				}

			} catch (Exception e) {
				System.out.println("Invalid groupchat from param: " + gidFromParam);
			}
		}
	}

	private static List<User> getAddableUsers(int gid, String uid) {
		List<User> friends = UserDAO.getAllFriends(uid);
		List<User> groupUsers = GroupChatDAO.getGroupChatUsers(gid);
		if (friends != null && groupUsers != null) {
			friends.removeAll(groupUsers);
			return friends;
		}
		else
			return new ArrayList<>();
	}

	public static String getAddableUsersOptions(int gid, String uid) {
		List<User> users = getAddableUsers(gid, uid);
		StringBuilder result = new StringBuilder();
		for (User user : users) {
			@Language("HTML") String option = "<option value='%s'>%s</option>".formatted(user.getUid(), user.getPseudo());
			result.append(option);
		}
		return result.toString();
	}

	public static List<User> getRemovableUsers(int gid) {
		List<User> groupUsers = GroupChatDAO.getGroupChatUsers(gid);
		if (groupUsers != null) {
			GroupChat groupChat = GroupChatDAO.getGroupChat(gid);
			if (groupChat == null) {
				System.out.println("Gid is wrong somehow :" + gid);
				return new ArrayList<>();
			}
			groupUsers.remove(UserDAO.findById(groupChat.getOwnerUid()));
			return groupUsers;
		}
		else
			return new ArrayList<>();
	}

	public static String getRemovableUsersOptions(int gid) {
		List<User> users = getRemovableUsers(gid);
		StringBuilder result = new StringBuilder();
		for (User user : users) {
			@Language("HTML") String option = "<option value='%s'>%s</option>".formatted(user.getUid(), user.getPseudo());
			result.append(option);
		}
		return result.toString();
	}
}
