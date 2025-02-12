package iutinfo.backleast.backleast.dao;

import iutinfo.backleast.backleast.pojo.Message;
import iutinfo.backleast.backleast.utils.DS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {

    public static void addMessage(Message message) {
        DS base = DS.getInstance();
        String sql = "insert into message values (?, ?, ?, ?, ?)";

        try(Connection con = base.getCon()) {
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, message.content());
            stm.setString(2, message.mid());
            stm.setString(3, message.uid());
            stm.setString(4, message.gid());
            stm.setString(5, message.date());

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static Message getMessage(String mid) {

        DS base = DS.getInstance();
        String sql = "select * from message where mid = ?";

        try(Connection con = base.getCon()) {
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, mid);

            ResultSet queryResult = stm.executeQuery();
            if (queryResult.next()) {
                return new Message(
                        queryResult.getString("content"),
                        queryResult.getString("mid"),
                        queryResult.getString("uid"),
                        queryResult.getString("gid"),
                        queryResult.getString("date")
                );
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return null;
    }

    public static void removeMessageContent(String mid) {
        DS base = DS.getInstance();
        String sql = "update message set content = '<deleted message>' where mid = ?";

        try(Connection con = base.getCon()) {
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, mid);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static List<Message> getAllMLUserMessages(String uid) {
        DS base = DS.getInstance();
        String sql = "select * from message where uid = ?";
        List<Message> messages = new ArrayList<>();

        try(Connection con = base.getCon()) {
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid);
            ResultSet queryResult = stm.executeQuery();
            while (queryResult.next()) {
                messages.add(new Message(
                        queryResult.getString("content"),
                        queryResult.getString("mid"),
                        queryResult.getString("uid"),
                        queryResult.getString("gid"),
                        queryResult.getString("date")
                ));
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return messages;
    }

    public static List<Message> getAllGroupChatMessages(String gid) {
        DS base = DS.getInstance();
        String sql = "select * from message where gid = ?";
        List<Message> messages = new ArrayList<>();

        try(Connection con = base.getCon()) {
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, gid);
            ResultSet queryResult = stm.executeQuery();
            while (queryResult.next()) {
                messages.add(new Message(
                        queryResult.getString("content"),
                        queryResult.getString("mid"),
                        queryResult.getString("uid"),
                        queryResult.getString("gid"),
                        queryResult.getString("date")
                ));
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return messages;
    }

    public static void deleteMessage(String mid) {
        DS base = DS.getInstance();
        String sql = "delete from message where mid = ?";

        try(Connection con = base.getCon()) {
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, mid);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

}
