package dao;


import org.intellij.lang.annotations.Language;
import pojo.Image;
import pojo.User;
import utils.Connector;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    private UserDAO() {
    }

    public static boolean addUser(User user) {
        @Language("SQL") String sql = "INSERT INTO mluser VALUES (?, ?, ?, ?)";

        try (Connector con = new Connector(sql)) {
            con.setString(1, user.getUid());
            con.setString(2, user.getPseudo());
            con.setString(3, user.getEmail());
            con.setString(4, user.getPassword());

            con.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }

    }

    public static User findById(String uid) {
        @Language("SQL") String sql = "SELECT * FROM mluser WHERE uid = ?";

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
        @Language("SQL") String sql = "DELETE FROM mluser WHERE uid = ?";

        try (Connector con = new Connector(sql)) {

            con.setString(1, uid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static List<User> getAllFriends(String uid) {
        @Language("SQL") String sql = "SELECT mluser.uid AS uid, iid, pseudo, email, password FROM mluser INNER JOIN friend_with ON mluser.uid = friend_with.friend_uid WHERE friend_with.uid = ?";

        try (Connector con = new Connector(sql)) {
            List<User> friend_with = new ArrayList<>();
            con.setString(1, uid);

            ResultSet queryResult = con.executeQuery();
            while (queryResult.next()) {
                friend_with.add(new User(queryResult));
            }
            return friend_with;
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
            return null;
        }
    }

    public static boolean addFriend(String uid, String friend_uid) {
        @Language("SQL") String sql = "INSERT INTO friend_with VALUES (?, ?)";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);
            con.setString(2, friend_uid);

            con.executeUpdate();
            return true;

        } catch (SQLException e) {
            String sqlState = e.getSQLState();
            switch (sqlState) {
                case "23505" -> {
                    System.out.println("Already have friend with uid: " + uid);
                }
                case "23503" -> {
                    System.out.println("Friend uid not found: " + friend_uid);
                }
                default -> {
                    System.out.println("Insert failed: " + e.getMessage());
                }
            }
            return false;
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
            return false;
        }
    }

    public static void unFriend(String uid, String friend_uid) {
        @Language("SQL") String sql = "DELETE FROM friend_with WHERE uid = ? AND friend_uid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);
            con.setString(2, friend_uid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void ModifyUser(String oldUid, String newUid, String pseudo, String email, String password) {
        @Language("SQL") String sql = "UPDATE mluser SET uid = ?, pseudo = ?, email = ?, password = ? WHERE uid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, newUid);
            con.setString(2, pseudo);
            con.setString(3, email);
            con.setString(4, password);
            con.setString(5, oldUid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static Image getUserPP(String uid) {
        Image image = new Image();
        @Language("SQL") String sql = "SELECT image, image FROM mluser INNER JOIN picture ON mluser.iid = picture.iid WHERE ? = mluser.uid;";

        try (Connector con = new Connector(sql)) {

            con.setString(1, uid);
            ResultSet rs = con.executeQuery();

            if (rs.next()) {
                byte[] data = rs.getBytes("image");
                image.setData(data);
            }
            else {
                System.out.println("Couldn't find image for uid: " + uid);
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return image;
    }
}
