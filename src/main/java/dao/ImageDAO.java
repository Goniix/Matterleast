package dao;

import org.intellij.lang.annotations.Language;
import utils.Connector;

import java.sql.ResultSet;

public class ImageDAO {

    public static int addPicture(byte[] image, String image_type) {
        @Language("SQL") String sql = "INSERT INTO picture(image) VALUES (?)";

        try (Connector con = new Connector(sql)) {
            con.setBytes(1, image);

            con.executeUpdate();

            @Language("SQL") String sql2 = "SELECT iid FROM picture WHERE image = ?";
            try (Connector con2 = new Connector(sql2)) {
                con2.setBytes(1, image);
                ResultSet queryResult = con2.executeQuery();
                if (queryResult.next()) {
                    return queryResult.getInt("iid");
                }
            } catch (Exception e) {
                System.out.println("Query failed: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return -1;
    }

    public static byte[] getImage(int iid) {
        @Language("SQL") String sql = "SELECT image FROM picture WHERE iid = ?";

        try (Connector con = new Connector(sql)) {
            con.setInt(1, iid);
            ResultSet queryResult = con.executeQuery();
            if (queryResult.next()) {
                return queryResult.getBytes("image");
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return null;
    }

}
