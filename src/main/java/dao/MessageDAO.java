package dao;


import org.intellij.lang.annotations.Language;
import pojo.Message;
import utils.Connector;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {

    public static void addMessage(Message message) {
        @Language("SQL")
        String sql = "INSERT INTO message VALUES (?, ?, ?, ?, ?)";

        try(Connector con = new Connector(sql)) {

            con.setString(1, message.content());
            con.setString(2, message.mid());
            con.setString(3, message.uid());
            con.setString(4, message.gid());
            con.setString(5, message.date());

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static Message getMessage(String mid) {
        @Language("SQL")
        String sql = "SELECT * FROM message WHERE mid = ?";

        try(Connector con = new Connector(sql)) {
            con.setString(1, mid);

            ResultSet queryResult = con.executeQuery();
            if (queryResult.next()) {
                return new Message(
                        queryResult.getString("content"),
                        queryResult.getString("mid"),
                        queryResult.getString("author_uid"),
                        queryResult.getString("sent_in_gid"),
                        queryResult.getString("date")
                );
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return null;
    }

    public static void removeMessageContent(String mid) {
        @Language("SQL")
        String sql = "UPDATE message SET content = '<deleted message>' WHERE mid = ?";

        try(Connector con = new Connector(sql)) {
            con.setString(1, mid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static List<Message> getAllMLUserMessages(String uid) {
        @Language("SQL")
        String sql = "SELECT * FROM message WHERE author_uid = ?";

        List<Message> messages = new ArrayList<>();

        try(Connector con = new Connector(sql)) {
            con.setString(1, uid);
            ResultSet queryResult = con.executeQuery();

            while (queryResult.next()) {
                messages.add(new Message(
                        queryResult.getString("content"),
                        queryResult.getString("mid"),
                        queryResult.getString("author_uid"),
                        queryResult.getString("sent_in_gid"),
                        queryResult.getString("date")
                ));
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return messages;
    }

    public static List<Message> getAllGroupChatMessages(String gid) {
        @Language("SQL")
        String sql = "SELECT * FROM message WHERE sent_in_gid = ?";

        List<Message> messages = new ArrayList<>();

        try(Connector con = new Connector(sql)) {
            con.setString(1, gid);
            ResultSet queryResult = con.executeQuery();

            while (queryResult.next()) {
                messages.add(new Message(
                        queryResult.getString("content"),
                        queryResult.getString("mid"),
                        queryResult.getString("author_uid"),
                        queryResult.getString("sent_in_gid"),
                        queryResult.getString("date")
                ));
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return messages;
    }

    public static void deleteMessage(String mid) {
        @Language("SQL")
        String sql = "delete FROM message WHERE mid = ?";

        try(Connector con = new Connector(sql)) {
            con.setString(1, mid);
            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

}
