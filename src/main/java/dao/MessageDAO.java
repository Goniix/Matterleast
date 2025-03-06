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
        @Language("SQL") String sql = "UPDATE message SET content = '<deleted message>' WHERE mid = ?";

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
                "ORDER BY date DESC ";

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

}
