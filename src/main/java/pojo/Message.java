package pojo;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

public final class Message {

    private final String content;
    private final String mid;
    private final String authorUid;
    private final String gid;
    private final String date;
    private final String authorPseudo;
    private final String iid;

    private Message(String content, String mid, String uid, String gid, String date, String authorPseudo, String iid) {
        this.content = content;
        this.mid = mid;
        this.authorUid = uid;
        this.gid = gid;
        this.date = date;
        this.authorPseudo = authorPseudo;
        this.iid = iid;
    }

    public Message(ResultSet rs) throws SQLException {
        this(rs.getString("content"), rs.getString("mid"), rs.getString("author_uid"), rs.getString("sent_in_gid"), rs.getString("date"), rs.getString("author_pseudo"), rs.getString("iid"));
    }

    public String getContent() {
        return content;
    }

    public String getMid() {
        return mid;
    }

    public String getAuthorUid() {
        return authorUid;
    }

    public String getGid() {
        return gid;
    }

    public String getDate() {
        return date;
    }

    public String getAuthorPseudo() {
        return authorPseudo;
    }

    public String getIid() {
        return iid;
    }

    public String html(String authUserUid) {

//        System.out.println(this.authorUid + "!=" + authUserUid);
        String messageOwnerClass = (this.authorUid.equals(authUserUid)) ? "yours" : "others";

        if (this.iid != null) {
            String html = """
                <div class="message-container %s">
                    <img class="message-image" src="/backleast/image?iid=%s" alt="image" style="max-width: 100%%;">
                    <p class="message-Author">%s</p>
                    <p class="message-content">%s</p>
                </div>
                """;
            return String.format(html, messageOwnerClass, this.iid, this.authorPseudo, this.content);
        }

        String html = """
                <div class="message-container %s">
                    <p class="message-Author">%s</p>
                    <p class="message-content">%s</p>
                </div>
                """;
        return String.format(html, messageOwnerClass, this.authorPseudo, this.content);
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
