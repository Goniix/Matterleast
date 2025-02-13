package dao;

import pojo.GroupChat;
import pojo.User;
import utils.DS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GroupChatDAO {

    public static void addGroupChat(GroupChat groupChat) {
        
        String sql = "insert into groupchat values (?, ?, ?)";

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
        
        String sql = "select * from groupchat where gid = ?";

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
        
        String sql = "delete from groupchat where gid = ?";

        try(Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, gid);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void addMLUserToGroupChat(String gid, String uid) {
        
        String sql = "insert into groupchat values (?, ?)"; //TODO les users du group chat sont dans belongs to

        try(Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, gid);
            stm.setString(2, uid);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void removeMLUserFromGroupChat(String gid, String uid) {
        
        String sql = "delete from groupchat where gid = ? and uid = ?"; //TODO la colonne uid dans groupchat c'est juste le owner

        try(Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, gid);
            stm.setString(2, uid);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static List<User> getAllGroupChatMLUsers(String gid) {
        
        String sql = "select * from groupchat where gid = ?"; //TODO wtf c'est quoi ça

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
