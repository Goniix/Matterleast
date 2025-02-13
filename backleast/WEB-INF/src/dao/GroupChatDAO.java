package dao;

import pojo.GroupChat;
import pojo.User;
import utils.DS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class GroupChatDAO {

    public static void addGroupChat(GroupChat groupChat) {

        String sql = "INSERT INTO groupchat VALUES (?, ?, ?)";

        try(Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, groupChat.gid());
            stm.setString(2, groupChat.uid());
            stm.setString(3, groupChat.name());

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static GroupChat getGroupChat(String gid) {

        String sql = "SELECT * FROM groupchat WHERE gid = ?";

        try(Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, gid);

            ResultSet queryResult = stm.executeQuery();
            if (queryResult.next()) {
                return new GroupChat(
                        queryResult.getString("gid"),
                        queryResult.getString("uid"),
                        queryResult.getString("name")
                );
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return null;
    }

    public static void deleteGroupChat(String gid) {

        String sql = "DELETE FROM groupchat WHERE gid = ?";

        try(Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, gid);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void addMLUserToGroupChat(String uid, String gid) {

        String sql = "INSERT INTO member_of VALUES (?, ?)";

        try(Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid);
            stm.setString(2, gid);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void removeMLUserFROMGroupChat(String uid, String gid) {

        String sql = "DELETE FROM member_of WHERE uid = ? and gid = ?";

        try(Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid);
            stm.setString(2, gid);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static List<User> getAllGroupChatMLUsers(String gid) {

        String sql = "SELECT * FROM member_of WHERE gid = ?";

        try(Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, gid);

            ResultSet queryResult = stm.executeQuery();
            List<User> users = new ArrayList<>();
            while (queryResult.next()) {
                users.add(UserDao.findById(queryResult.getString("uid")));
            }
            return users;
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return null;
    }

}
