package iutinfo.backleast.backleast.model;

import iutinfo.backleast.backleast.utils.DS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MLUserDao {

    public static void addMLUser(MLUser user) {
        DS base = DS.getInstance();
        String sql = "insert into mluser values (?, ?, ?, ?)";

        try (Connection con = base.getCon()) {
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, user.uid());
            stm.setString(2, user.pseudo());
            stm.setString(3, user.email());
            stm.setString(4, user.password());

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static MLUser getMLUser(String uid) {

        DS base = DS.getInstance();
        String sql = "select * from mluser where uid = ?";

        try (Connection con = base.getCon()) {
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid);

            ResultSet queryResult = stm.executeQuery();
            if (queryResult.next()) {
                return new MLUser(
                        queryResult.getString("uid"),
                        queryResult.getString("pseudo"),
                        queryResult.getString("email"),
                        queryResult.getString("password")
                );
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return null;
    }

    public static MLUser TESTONLYgetAnyMLUser() {
        DS base = DS.getInstance();
        String sql = "select * from mluser limit 1";
        Connection con = base.getCon();
        try {
            PreparedStatement stm = con.prepareStatement(sql);

            ResultSet queryResult = stm.executeQuery();
            if (queryResult.next()) {
                return new MLUser(
                        queryResult.getString("uid"),
                        queryResult.getString("pseudo"),
                        queryResult.getString("email"),
                        queryResult.getString("password")
                );
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return null;
    }

    public static void deleteMLUser(String uid) {
        DS base = DS.getInstance();
        String sql = "delete from mluser where uid = ?";

        try (Connection con = base.getCon()) {
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static List<MLUser> getAllMLUserFriends(String uid) {
        DS base = DS.getInstance();
        String sql = "select * from mluser where uid in (select uid2 from friend where uid1 = ?)";
        List<MLUser> friends = new ArrayList<>();

        try (Connection con = base.getCon()) {
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid);

            ResultSet queryResult = stm.executeQuery();
            while (queryResult.next()) {
                friends.add(new MLUser(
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
        DS base = DS.getInstance();
        String sql = "insert into friend values (?, ?)";

        try (Connection con = base.getCon()) {
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid1);
            stm.setString(2, uid2);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void unFriend(String uid1, String uid2) {
        DS base = DS.getInstance();
        String sql = "delete from friend where uid1 = ? and uid2 = ?";

        try (Connection con = base.getCon()) {
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, uid1);
            stm.setString(2, uid2);

            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

}
