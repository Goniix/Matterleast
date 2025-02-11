package iutinfo.backleast.backleast.model;

import iutinfo.backleast.backleast.utils.DS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MLUserDao {
    public static MLUser getMLUser(String uid) {

        DS base = DS.getInstance();
        String sql = "select * from mluser where uid = ?";

        try(Connection con = base.getCon()) {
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
}
