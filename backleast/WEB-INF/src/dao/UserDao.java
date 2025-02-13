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
        String sql = "insert into mluser values (?, ?, ?, ?)";
        try(Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, user.uid());
            stm.setString(2, user.pseudo());
            stm.setString(3, user.email());
            stm.setString(4, user.password());

            stm.executeUpdate();
            return true;
        } catch (Exception e){
            System.out.println(e.getMessage());
            return false;
        }



    }

    public static User findById(String uid) throws SQLException {

        String sql = "select * from mluser where uid = ?";

        try(Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid);

            ResultSet queryResult = stm.executeQuery();
            if (queryResult.next()) {
                return new User(
                        queryResult.getString("uid"),
                        queryResult.getString("pseudo"),
                        queryResult.getString("email"),
                        queryResult.getString("password")
                );
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

        return null;
    }

    public static void deleteById(String uid) {
        String sql = "delete from mluser where uid = ?";

        try (Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);

            stm.setString(1, uid);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static List<User> findAll(String uid) {
        String sql = "select * from mluser where uid in (select uid2 from friend where uid1 = ?)";
        List<User> friends = new ArrayList<>();

        try (Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid);

            ResultSet queryResult = stm.executeQuery();
            while (queryResult.next()) {
                friends.add(new User(
                        queryResult.getString("uid"),
                        queryResult.getString("pseudo"),
                        queryResult.getString("email"),
                        queryResult.getString("password")
                ));
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return friends;
    }

    public static void addFriend(String uid1, String uid2) {
        String sql = "insert into friends values (?, ?)";

        try (Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid1);
            stm.setString(2, uid2);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void unFriend(String uid1, String uid2) {
        String sql = "delete from friends where uid1 = ? and uid2 = ?";

        try (Connection con = DS.getConnection()) {
            if(con == null) throw new DS.InvalidConnectionException();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid1);
            stm.setString(2, uid2);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

}
