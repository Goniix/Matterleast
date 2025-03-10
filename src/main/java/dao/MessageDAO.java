package dao;


import org.intellij.lang.annotations.Language;
import pojo.Message;
import utils.Connector;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {

    public static void addMessage(String uid, Integer gid, String content) {
        addMessage(uid,gid,null,content);
    }

    public static void addMessage(String uid, Integer gid, Integer iid, String content) {
        @Language("SQL") String sql = "INSERT INTO message(author_uid, sent_in_gid, iid, content, date) VALUES (?, ?, ?, ?, NOW())";

        try (Connector con = new Connector(sql)) {

            con.setString(1, uid);
            con.setInt(2, gid);
            if(iid != null) con.setInt(3, iid);
            else con.setNull(3);
            con.setString(4, content);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("addMessage failed: " + e.getMessage());
        }
    }

    public static void removeMessageContent(String mid) {
        @Language("SQL") String sql = "UPDATE message SET content = '<deleted message>', iid = 0 WHERE mid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, mid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static List<Message> getAllGroupChatMessages(int gid) {
        @Language("SQL")
        String sql = "SELECT mid, author_uid, sent_in_gid, content, date, mluser.pseudo AS author_pseudo, message.iid " +
                "FROM message INNER JOIN mluser ON message.author_uid = mluser.uid " +
                "WHERE sent_in_gid = ? " +
                "ORDER BY date";

        List<Message> messages = new ArrayList<>();

        try (Connector con = new Connector(sql)) {
            con.setInt(1, gid);
            ResultSet queryResult = con.executeQuery();

            while (queryResult.next()) {
                messages.add(new Message(queryResult));
            }
        } catch (Exception e) {
            System.out.println("getAllGroupChatMessages failed: " + e.getMessage());
        }
        return messages;
    }

    public static void deleteMessage(String mid) {
        @Language("SQL") String sql = "delete FROM message WHERE mid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, mid);
            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("deleteMessage failed: " + e.getMessage());
        }
    }

    public static void likeMessage(String uid, int mid) {
        @Language("SQL") String sql = "INSERT INTO likes(uid, mid) VALUES (?, ?)";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);
            con.setInt(2, mid);
            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("likeMessage failed: " + e.getMessage());
        }
    }

    public static void unlikeMessage(String uid, int mid) {
        @Language("SQL") String sql = "DELETE FROM likes WHERE uid = ? AND mid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);
            con.setInt(2, mid);
            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("unlikeMessage failed: " + e.getMessage());
        }
    }

    public static boolean userHasLikedMessage(String uid, int mid) {
        @Language("SQL") String sql = "SELECT 1 FROM likes WHERE uid = ? AND mid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);
            con.setInt(2, mid);
            ResultSet queryResult = con.executeQuery();
            return queryResult.next();
        } catch (Exception e) {
            System.out.println("userHasLikedMessage failed: " + e.getMessage());
            return false;
        }
    }

    public static boolean userCanSeeMessage(String uid, int mid) {
        @Language("SQL") String sql = """
            SELECT 1 WHERE EXISTS (
                SELECT 1 FROM message m
                WHERE m.mid = ? AND m.author_uid = ?
            )
            OR EXISTS (
                SELECT 1 FROM message m
                INNER JOIN member_of mo ON m.sent_in_gid = mo.gid
                WHERE m.mid = ? AND mo.uid = ?
            )
            OR EXISTS (
                SELECT 1 FROM message m
                INNER JOIN mluser sender ON m.author_uid = sender.uid
                INNER JOIN member_of mo1 ON sender.uid = mo1.uid
                INNER JOIN member_of mo2 ON mo1.gid = mo2.gid
                WHERE m.mid = ? AND mo2.uid = ?
            )
            """;
        try (Connector con = new Connector(sql)) {
            // Parameters (same order as query placeholders)
            con.setInt(1, mid);       // message.mid (direct access)
            con.setString(2, uid);   // message.sent_by_uid (direct access)
            con.setInt(3, mid);       // message.mid (group access)
            con.setString(4, uid);    // member_of.uid (group access)
            con.setInt(5, mid);       // message.mid (shared groups access)
            con.setString(6, uid);    // member_of.uid (shared groups access)

            ResultSet rs = con.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println("userCanSeeMessage failed: " + e.getMessage());
            return false;
        }
    }

    public static int getLikeCount(int mid) {
        @Language("SQL") String sql = "SELECT COUNT(*) FROM likes WHERE mid = ?";
        try (Connector con = new Connector(sql)) {
            con.setInt(1, mid);
            ResultSet queryResult = con.executeQuery();
            if (queryResult.next()) {
                return queryResult.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("getLikeCount failed: " + e.getMessage());
        }
        return 0;
    }

    public static void cleanMessages() {
        @Language("SQL") String sql = "DELETE FROM message WHERE date < NOW() - INTERVAL '1 week'";

        try (Connector con = new Connector(sql)) {
            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("cleanMessages failed: " + e.getMessage());
        }
    }

}
