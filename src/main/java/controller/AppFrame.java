package controller;

import dao.GroupChatDAO;
import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pojo.GroupChat;
import pojo.Image;
import pojo.User;
import utils.Paths;

import java.io.IOException;
import java.util.Base64;
import java.util.List;

import static controller.Image.image_type;

@WebServlet(Paths.INDEX)
public class AppFrame extends HttpServlet {
    public static String getGroupChatsHTML(HttpServletRequest req) {
        User user = Auth.getUserFromSession(req.getSession(false));
        String html = "";

        List<GroupChat> usersGroups = GroupChatDAO.getUserGroupChats(user.getUid());
        if (usersGroups != null) {
            for (GroupChat groupChat : usersGroups) {
                html += "<a href='" + req.getContextPath() + Paths.INDEX + "?gid=" + groupChat.getGid() + "&gname=" + groupChat.getGroupName() + "' class='btn contact-container round-box highlight-hover'>";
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
                GroupChat dm = AppFrame.getDm(user.getUid(), friend.getUid());
                html += "<a href='" + req.getContextPath() + Paths.INDEX + "?gid=" + dm.getGid() + "&gname=" + friend.getPseudo() + "' class='btn contact-container round-box highlight-hover'>";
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

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (!Auth.checkSessionIsValid(session)) {
            Paths.redirectTo(req, resp, Paths.AUTH);
        }
        else {
            User user = Auth.getUserFromSession(session);
            Image userImage = UserDAO.getUserPP(user.getUid());
            if (userImage.getData() != null) {
                String base64Image = Base64.getEncoder().encodeToString(userImage.getData());
                String imageUri = "data:" + image_type + ";base64," + base64Image;
                req.setAttribute("imageUri", imageUri);

            }
            else {
                req.setAttribute("imageUri", "data:image/webp;base64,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bWJlciAyMiwgMjAyNCBpbiBQaG9lbml4LCBBcml6b25hLiBUaGUgYW5udWFsIGZvdXIgZGF5IGNvbmZlcmVuY2UgZ2VhcmVkIHRvd2FyZCBlbmVyZ2l6aW5nIGFuZCBjb25uZWN0aW5nIGNvbnNlcnZhdGl2ZSB5b3V0aCBob3N0cyBzb21lIG9mIHRoZSBjb3VudHJ5J3MgbGVhZGluZyBjb25zZXJ2YXRpdmUgcG9saXRpY2lhbnMgYW5kIGFjdGl2aXN0cy4gKFBob3RvIGJ5IFJlYmVjY2EgTm9ibGUvR2V0dHkgSW1hZ2VzKTIwMjQgR2V0dHkgSW1hZ2VzLAEAAAEAAAAsAQAAAQAAAABYTVAgBAcAAGh0dHA6Ly9ucy5hZG9iZS5jb20veGFwLzEuMC8APD94cGFja2V0IGJlZ2luPSLvu78iIGlkPSJXNU0wTXBDZWhpSHpyZVN6TlRjemtjOWQiPz4KPHg6eG1wbWV0YSB4bWxuczp4PSJhZG9iZTpuczptZXRhLyI+Cgk8cmRmOlJERiB4bWxuczpyZGY9Imh0dHA6Ly93d3cudzMub3JnLzE5OTkvMDIvMjItcmRmLXN5bnRheC1ucyMiPgoJCTxyZGY6RGVzY3JpcHRpb24gcmRmOmFib3V0PSIiIHhtbG5zOnBob3Rvc2hvcD0iaHR0cDovL25zLmFkb2JlLmNvbS9waG90b3Nob3AvMS4wLyIgeG1sbnM6SXB0YzR4bXBDb3JlPSJodHRwOi8vaXB0Yy5vcmcvc3RkL0lwdGM0eG1wQ29yZS8xLjAveG1sbnMvIiAgIHhtbG5zOkdldHR5SW1hZ2VzR0lGVD0iaHR0cDovL3htcC5nZXR0eWltYWdlcy5jb20vZ2lmdC8xLjAvIiB4bWxuczpkYz0iaHR0cDovL3B1cmwub3JnL2RjL2VsZW1lbnRzLzEuMS8iIHhtbG5zOnBsdXM9Imh0dHA6Ly9ucy51c2VwbHVzLm9yZy9sZGYveG1wLzEuMC8iICB4bWxuczppcHRjRXh0PSJodHRwOi8vaXB0Yy5vcmcvc3RkL0lwdGM0eG1wRXh0LzIwMDgtMDItMjkvIiB4bWxuczp4bXBSaWdodHM9Imh0dHA6Ly9ucy5hZG9iZS5jb20veGFwLzEuMC9yaWdodHMvIiBkYzpSaWdodHM9IjIwMjQgR2V0dHkgSW1hZ2VzIiBwaG90b3Nob3A6Q3JlZGl0PSJHZXR0eSBJbWFnZXMiIEdldHR5SW1hZ2VzR0lGVDpBc3NldElEPSIyMTkwNDg1ODYyIiB4bXBSaWdodHM6V2ViU3RhdGVtZW50PSJodHRwczovL3d3dy5nZXR0eWltYWdlcy5jb20vZXVsYT91dG1fbWVkaXVtPW9yZ2FuaWMmYW1wO3V0bV9zb3VyY2U9Z29vZ2xlJmFtcDt1dG1fY2FtcGFpZ249aXB0Y3VybCIgcGx1czpEYXRhTWluaW5nPSJodHRwOi8vbnMudXNlcGx1cy5vcmcvbGRmL3ZvY2FiL0RNSS1QUk9ISUJJVEVELUVYQ0VQVFNFQVJDSEVOR0lORUlOREVYSU5HIiA+CjxkYzpjcmVhdG9yPjxyZGY6U2VxPjxyZGY6bGk+UmViZWNjYSBOb2JsZTwvcmRmOmxpPjwvcmRmOlNlcT48L2RjOmNyZWF0b3I+PGRjOmRlc2NyaXB0aW9uPjxyZGY6QWx0PjxyZGY6bGkgeG1sOmxhbmc9IngtZGVmYXVsdCI+UEhPRU5JWCwgQVJJWk9OQSAtIERFQ0VNQkVSIDIyOiBVLlMuIFByZXNpZGVudC1lbGVjdCBEb25hbGQgVHJ1bXAgc21pbGVzIGR1cmluZyBUdXJuaW5nIFBvaW50IFVTQSZhcG9zO3MgQW1lcmljYUZlc3QgYXQgdGhlIFBob2VuaXggQ29udmVudGlvbiBDZW50ZXIgb24gRGVjZW1iZXIgMjIsIDIwMjQgaW4gUGhvZW5peCwgQXJpem9uYS4gVGhlIGFubnVhbCBmb3VyIGRheSBjb25mZXJlbmNlIGdlYXJlZCB0b3dhcmQgZW5lcmdpemluZyBhbmQgY29ubmVjdGluZyBjb25zZXJ2YXRpdmUgeW91dGggaG9zdHMgc29tZSBvZiB0aGUgY291bnRyeSZhcG9zO3MgbGVhZGluZyBjb25zZXJ2YXRpdmUgcG9saXRpY2lhbnMgYW5kIGFjdGl2aXN0cy4gKFBob3RvIGJ5IFJlYmVjY2EgTm9ibGUvR2V0dHkgSW1hZ2VzKTwvcmRmOmxpPjwvcmRmOkFsdD48L2RjOmRlc2NyaXB0aW9uPgo8cGx1czpMaWNlbnNvcj48cmRmOlNlcT48cmRmOmxpIHJkZjpwYXJzZVR5cGU9J1Jlc291cmNlJz48cGx1czpMaWNlbnNvclVSTD5odHRwczovL3d3dy5nZXR0eWltYWdlcy5jb20vZGV0YWlsLzIxOTA0ODU4NjI/dXRtX21lZGl1bT1vcmdhbmljJmFtcDt1dG1fc291cmNlPWdvb2dsZSZhbXA7dXRtX2NhbXBhaWduPWlwdGN1cmw8L3BsdXM6TGljZW5zb3JVUkw+PC9yZGY6bGk+PC9yZGY6U2VxPjwvcGx1czpMaWNlbnNvcj4KCQk8L3JkZjpEZXNjcmlwdGlvbj4KCTwvcmRmOlJERj4KPC94OnhtcG1ldGE+Cjw/eHBhY2tldCBlbmQ9InciPz4K");
            }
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


        switch (type) {
            case "group":
                int groupId;
                try {
                    groupId = Integer.parseInt(req.getParameter("index"));
                } catch (
                        NumberFormatException e) {
                    System.out.println("Couldn't add/edit group : " + e.getMessage());
                    Paths.redirectTo(req, resp, Paths.INDEX);
                    return;
                }
                GroupChat newGroup = new GroupChat(groupId, authUser.getUid(), 1, groupName, false);
                if (groupId == -1) {
                    System.out.println("Creating new group");
                    int gid = GroupChatDAO.addGroupChat(newGroup);
                    GroupChatDAO.addUserToGroupChat(authUser.getUid(), gid);
                }
                else {
                    System.out.println("updating existing group");
                    GroupChatDAO.updateGroupChat(newGroup);
                }
                break;
            case "friend":
                String friendUid = req.getParameter("friend-uid");
                UserDAO.addFriend(authUser.getUid(),friendUid);
                break;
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
        Paths.redirectTo(req, resp, Paths.INDEX);
    }

    private static GroupChat getDm(String uid1,String uid2){
        GroupChat dm = GroupChatDAO.getDm(uid1,uid2);
        if(dm == null){
            int newDmId = GroupChatDAO.addGroupChat(new GroupChat(-1,uid1,1,"DM"+uid1+uid2,true));
            GroupChatDAO.addUserToGroupChat(uid1,newDmId);
            GroupChatDAO.addUserToGroupChat(uid2,newDmId);
            dm = GroupChatDAO.getDm(uid1,uid2);
        }
        return dm;
    }
}
