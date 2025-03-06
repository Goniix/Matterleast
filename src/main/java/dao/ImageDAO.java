package dao;

import org.intellij.lang.annotations.Language;
import pojo.Image;
import utils.Connector;

import java.sql.ResultSet;

public class ImageDAO {

    public static int addPicture(Image image) {
        @Language("SQL") String sql = "INSERT INTO picture(image) VALUES (?)";

        try (Connector con = new Connector(sql)) {
            con.setBytes(1, image.getData());

            con.executeUpdate();

            @Language("SQL") String sql2 = "SELECT iid FROM picture WHERE image = ?";
            try (Connector con2 = new Connector(sql2)) {
                con2.setBytes(1, image.getData());
                ResultSet queryResult = con2.executeQuery();
                if (queryResult.next()) {
                    return queryResult.getInt("iid");
                }
            } catch (Exception e) {
                System.out.println("Query failed: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("addPicture failed: " + e.getMessage());
        }
        return -1;
    }

    public static Image getImage(int iid) {
        @Language("SQL") String sql = "SELECT image FROM picture WHERE iid = ?";
        Image res = new Image();
        try (Connector con = new Connector(sql)) {
            con.setInt(1, iid);
            ResultSet queryResult = con.executeQuery();
            if (queryResult.next()) {
                res.setData(queryResult.getBytes("image"));
            }
        } catch (Exception e) {
            System.out.println("getImage failed: " + e.getMessage());
        }
        return res;
    }

    public static boolean userCanSeeImage(int iid, String uid) {

        @Language("SQL") String sql1 = "SELECT iid FROM mluser WHERE uid = ? AND iid = ?";
        try (Connector con = new Connector(sql1)) {
            con.setString(1, uid);
            con.setInt(2, iid);
            ResultSet queryResult1 = con.executeQuery();
            if (queryResult1.next()) return true;
        } catch (Exception e) {
            System.out.println("userCanSeeImage failed: " + e.getMessage());
        }

        @Language("SQL") String sql2 = "SELECT iid FROM groupchat WHERE gid IN (SELECT gid FROM member_of WHERE uid = ?) AND iid = ?";
        try (Connector con = new Connector(sql2)) {
            con.setString(1, uid);
            con.setInt(2, iid);
            ResultSet queryResult2 = con.executeQuery();
            if (queryResult2.next()) return true;
        } catch (Exception e) {
            System.out.println("userCanSeeImage failed: " + e.getMessage());
        }

        @Language("SQL") String sql3 = "SELECT iid FROM message WHERE sent_in_gid IN (SELECT gid FROM member_of WHERE uid = ?) AND iid = ?";
        try (Connector con = new Connector(sql3)) {
            con.setString(1, uid);
            con.setInt(2, iid);
            ResultSet queryResult3 = con.executeQuery();
            if (queryResult3.next()) return true;
        } catch (Exception e) {
            System.out.println("userCanSeeImage failed: " + e.getMessage());
        }

        @Language("SQL") String sql4 = "SELECT mluser.iid FROM mluser where mluser.uid IN (SELECT DISTINCT mo1.uid FROM member_of AS mo1 WHERE mo1.gid IN (SELECT DISTINCT mo2.gid FROM member_of AS mo2 WHERE mo2.uid=?)) AND mluser.iid = ?";
        try (Connector con = new Connector(sql4)) {
            con.setString(1, uid);
            con.setInt(2, iid);
            ResultSet queryResult4 = con.executeQuery();
            if (queryResult4.next()) return true;
        } catch (Exception e) {
            System.out.println("userCanSeeImage failed: " + e.getMessage());
        }
        return false;
    }

    public static void deleteCurrentPP(String uid) {
        @Language("SQL") String sql1 = "DELETE FROM picture WHERE iid = (SELECT iid FROM mluser WHERE uid = ?)";

        try (Connector con = new Connector(sql1)) {
            con.setString(1, uid);
            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("deleteImage failed: " + e.getMessage());
        }

        @Language("SQL") String sql2 = "UPDATE mluser SET iid = 1 WHERE uid = ?";
        try (Connector con = new Connector(sql2)) {
            con.setString(1, uid);
            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("deleteImage failed: " + e.getMessage());
        }
    }
}
