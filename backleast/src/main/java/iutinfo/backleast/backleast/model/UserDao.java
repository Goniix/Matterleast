package iutinfo.backleast.backleast.model;

import iutinfo.backleast.backleast.utils.DS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDao {
    public static User getUser(String uid) {

        DS base = DS.getInstance();
        Connection con = base.getCon();
        String sql = "select * from mluser where uid = ?";
        try {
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
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
