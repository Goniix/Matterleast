package pojo;


import dao.MessageDAO;
import utils.Paths;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Message {

    private final String content;
    private final int mid;
    private final String authorUid;
    private final int gid;
    private final String date;
    private final String authorPseudo;
    private final int iid;

    private Message(String content, int mid, String uid, int gid, String date, String authorPseudo, int iid) {
        this.content = content;
        this.mid = mid;
        this.authorUid = uid;
        this.gid = gid;
        this.date = date;
        this.authorPseudo = authorPseudo;
        this.iid = iid;
    }

    public Message(ResultSet rs) throws SQLException {
        this(rs.getString("content"), rs.getInt("mid"), rs.getString("author_uid"), rs.getInt("sent_in_gid"), rs.getString("date"), rs.getString("author_pseudo"), rs.getInt("iid"));
    }

    public String getContent() {
        return content;
    }

    public int getMid() {
        return mid;
    }

    public String getAuthorUid() {
        return authorUid;
    }

    public int getGid() {
        return gid;
    }

    public String getDate() {
        return date;
    }

    public String getAuthorPseudo() {
        return authorPseudo;
    }

    public int getIid() {
        return iid;
    }

    public String html(String authUserUid, boolean lastBlockMessage) {
        boolean hasLiked = MessageDAO.userHasLikedMessage(authUserUid, mid);
        int likeCount = MessageDAO.getLikeCount(mid);

        String messageOwnerClass = (this.authorUid.equals(authUserUid)) ? "yours" : "others";
        String shouldMarginBellow = (lastBlockMessage) ? "lastOfBlock" : "";
        StringBuilder html = new StringBuilder();
        html.append("<div class='message-container %s %s'>".formatted(messageOwnerClass,shouldMarginBellow));
        if (this.iid != 0) {
            html.append("<img class='message-image' src='/backleast/image?iid=%s' alt='image'>".formatted(this.iid));
        }
        html.append("<p class='message-content'>%s</p>".formatted(this.content));

        html.append("<div class='like-section'>");
        html.append("<form action='/backleast%s?gid=%s' method='post' class='like-form'>".formatted(Paths.LIKE, getGid()));
        html.append("<input type='hidden' name='mid' value='%s'>".formatted(mid));
        html.append("<button type='submit' class='like-button %s'>".formatted(hasLiked ? "liked" : ""));
        html.append("❤️ %d".formatted(likeCount));
        html.append("</button>");
        html.append("</form>");
        html.append("</div>");

        html.append("</div>");
        if (lastBlockMessage) {
            html.append("<p class='message-Author %s'>%s</p>".formatted(messageOwnerClass,this.authorPseudo));
        }

        return html.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this)
            return true;
        if (obj == null || obj.getClass() != this.getClass())
            return false;
        var that = (Message) obj;
        return Objects.equals(this.content, that.content) && Objects.equals(this.mid, that.mid) && Objects.equals(this.authorUid, that.authorUid) && Objects.equals(this.gid, that.gid) && Objects.equals(this.date, that.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content, mid, authorUid, gid, date);
    }

    @Override
    public String toString() {
        return "Message[" + "content=" + content + ", " + "mid=" + mid + ", " + "uid=" + authorUid + ", " + "gid=" + gid + ", " + "date=" + date + ']';
    }

}
