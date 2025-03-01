package controller;

import dao.GroupChatDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pojo.GroupChat;
import pojo.User;
import utils.Paths;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(Paths.INDEX)
public class AppFrame extends HttpServlet {
    public static String getGroupChatsHTML(HttpServletRequest req) {
        User user = Auth.getUserFromSession(req.getSession(false));
        String html = "";

        List<GroupChat> usersGroups = GroupChatDAO.getAllThisUsersGroupChats(user.getUid());
        if (usersGroups != null) {
            for (GroupChat groupChat : usersGroups) {
                html += "<a href='" + req.getContextPath() + Paths.INDEX + "?gid=" + groupChat.getGid() + "&gname="+groupChat.getGroupName()+"' class='btn contact-container round-box highlight-hover'>";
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

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (!Auth.checkSessionIsValid(session)) {
            Paths.redirectTo(req, resp, Paths.AUTH);
        }
        else {
            String view = req.getParameter("view");
            if (view != null && view.equals("friends")) {
                req.setAttribute("view", "friends");
            }
            else {
                req.setAttribute("view", "groups");
            }
            Paths.forwardTo(req, resp, "/WEB-INF/app.jsp");

        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        out.println("tom");
        /*
        TODO check discord
        params:
        - type -> "group" ou "friend" en fonction du type de form envoyé
        - index ->
            - pour les groupes : -1 pour ajouter un nouveau groupe, un index >= 0 pour modifier un groupe existant (vérifier si l'user est bien l'owner du groupe
            - pour les amis : un uid, ajoute en amis si pas déjà amis, sinon l'enlève
        - group-image -> l'image du groupe (tu sais quoi faire bébou)
         */
    }
}
