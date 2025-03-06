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
        @Language("SQL") String sql = "SELECT iid FROM message WHERE sent_in_gid IN (SELECT gid FROM member_of WHERE uid = ?) AND iid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);
            con.setInt(2, iid);
            ResultSet queryResult = con.executeQuery();
            return queryResult.next();
        } catch (Exception e) {
            System.out.println("userCanSeeImage failed: " + e.getMessage());
        }
        return false;
    }
}
