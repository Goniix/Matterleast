package dao;


import pojo.User;
import utils.DS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDao {
    private UserDao() {
    }

    public static boolean addUser(User user) {
        String sql = "INSERT INTO mluser VALUES (?, ?, ?, ?)";
        try (Connection con = DS.getConnection()) {
            if (con == null)
                throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, user.uid());
            stm.setString(2, user.pseudo());
            stm.setString(3, user.email());
            stm.setString(4, user.password());

            stm.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }

    }

    public static User findById(String uid) throws SQLException {

        String sql = "SELECT * FROM mluser WHERE uid = ?";

        try (Connection con = DS.getConnection()) {
            if (con == null)
                throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid);

            ResultSet queryResult = stm.executeQuery();
            if (queryResult.next()) {
                return new User(queryResult);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    public static void deleteById(String uid) {
        String sql = "delete FROM mluser WHERE uid = ?";

        try (Connection con = DS.getConnection()) {
            if (con == null)
                throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);

            stm.setString(1, uid);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static List<User> findAll(String uid) {
        String sql = "SELECT * FROM mluser WHERE mluser.uid in (SELECT friend_uid FROM friend_with WHERE friend_with.uid = ?)";
        List<User> friend_with = new ArrayList<>();

        try (Connection con = DS.getConnection()) {
            if (con == null)
                throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid);

            ResultSet queryResult = stm.executeQuery();
            while (queryResult.next()) {
                friend_with.add(new User(queryResult));
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return friend_with;
    }

    public static void addFriend(String uid, String friend_uid) {
        String sql = "insert into friend_with values (?, ?)";

        try (Connection con = DS.getConnection()) {
            if (con == null)
                throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid);
            stm.setString(2, friend_uid);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void unFriend(String uid, String friend_uid) {
        String sql = "delete FROM friend_with WHERE uid = ? and friend_uid = ?";

        try (Connection con = DS.getConnection()) {
            if (con == null)
                throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid);
            stm.setString(2, friend_uid);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

}
