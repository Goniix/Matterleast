package dao;


import pojo.User;
import utils.Connector;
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

        try (Connector con = new Connector(sql)) {
            con.setString(1, user.uid());
            con.setString(2, user.pseudo());
            con.setString(3, user.email());
            con.setString(4, user.password());

            con.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }

    }

    public static User findById(String uid) throws SQLException {

        String sql = "SELECT * FROM mluser WHERE uid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);

            ResultSet queryResult = con.executeQuery();
            if (queryResult.next()) {
                return new User(queryResult);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    public static void deleteById(String uid) {
        String sql = "DELETE FROM mluser WHERE uid = ?";

        try (Connector con = new Connector(sql)) {

            con.setString(1, uid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static List<User> findAll(String uid) {
        String sql = "SELECT * FROM mluser WHERE mluser.uid in (SELECT friend_uid FROM friend_with WHERE friend_with.uid = ?)";
        List<User> friend_with = new ArrayList<>();

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);

            ResultSet queryResult = con.executeQuery();
            while (queryResult.next()) {
                friend_with.add(new User(queryResult));
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return friend_with;
    }

    public static void addFriend(String uid, String friend_uid) {
        String sql = "INSERT INTO friend_with VALUES (?, ?)";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);
            con.setString(2, friend_uid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void unFriend(String uid, String friend_uid) {
        String sql = "DELETE FROM friend_with WHERE uid = ? AND friend_uid = ?";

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
