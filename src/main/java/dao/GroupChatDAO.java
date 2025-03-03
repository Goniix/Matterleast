package dao;

import org.intellij.lang.annotations.Language;
import pojo.GroupChat;
import pojo.User;
import utils.Connector;
import utils.DS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupChatDAO {

    public static void addGroupChat(GroupChat groupChat) {
        @Language("SQL")
        String sql = "INSERT INTO groupchat(owner_uid, iid, group_name, isdm) VALUES (?, ?, ?, ?)";

        try (Connector con = new Connector(sql)) {
            con.setString(1, groupChat.getOwnerUid());
            con.setString(2, groupChat.getiid());
            con.setString(3, groupChat.getGroupName());
            con.setBoolean(4, groupChat.getIsDM());

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static GroupChat getGroupChat(String gid) {
        @Language("SQL")
        String sql = "SELECT * FROM groupchat WHERE gid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, gid);

            ResultSet queryResult = con.executeQuery();
            if (queryResult.next()) {
                return new GroupChat(queryResult);
            }
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
        return null;
    }

    public static void deleteGroupChat(String gid) {
        @Language("SQL")
        String sql = "DELETE FROM groupchat WHERE gid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, gid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void addUserToGroupChat(String uid, String gid) {
        @Language("SQL")
        String sql = "INSERT INTO member_of VALUES (?, ?)";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);
            con.setString(2, gid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void removeUserFROMGroupChat(String uid, String gid) {
        @Language("SQL")
        String sql = "DELETE FROM member_of WHERE uid = ? and gid = ?";

        try (Connector con = new Connector(sql)) {

            con.setString(1, uid);
            con.setString(2, gid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static Map<String, User> mapGroupchatUsers(String gid) {
        @Language("SQL")
        String sql = "SELECT us.uid, us.pseudo, us.email, us.password " +
                "FROM member_of AS memb INNER JOIN mluser AS us ON memb.uid = us.uid " +
                "WHERE gid = ?";

        try (Connector con = new Connector(sql)) {

            con.setString(1, gid);

            ResultSet queryResult = con.executeQuery();
            Map<String, User> usersMap = new HashMap<>();
            while (queryResult.next()) {
                String uid = queryResult.getString("uid");
                usersMap.put(uid, new User(queryResult));
            }
            return usersMap;
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
            return null;
        }

    }

    public static Map<String, String> mapGroupchatUserNames(String gid) {
        @Language("SQL")
        String sql = "SELECT us.uid AS uid, us.pseudo AS pseudo " +
                "FROM member_of AS memb INNER JOIN mluser AS us ON memb.uid = us.uid " +
                "WHERE gid = ?";

        try (Connector con = new Connector(sql)) {

            con.setString(1, gid);

            ResultSet queryResult = con.executeQuery();
            Map<String, String> usersMap = new HashMap<>();
            while (queryResult.next()) {
                String uid = queryResult.getString("uid");
                String pseudo = queryResult.getString("pseudo");
                usersMap.put(uid, pseudo);
            }
            return usersMap;
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
            return null;
        }

    }

    public static boolean userBelongsToGroupChat(String uid, int gid) {
        @Language("SQL")
        String sql = "SELECT * FROM member_of WHERE uid = ? and gid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);
            con.setInt(2, gid);

            ResultSet queryResult = con.executeQuery();
            return queryResult.next();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
            return false;
        }
    }

    public static List<GroupChat> getAllThisUsersGroupChats(String uid) {
        @Language("SQL")
        String sql = "SELECT g.gid, g.owner_uid, g.iid, g.group_name, g.isdm " +
                "FROM member_of AS m INNER JOIN groupchat AS g ON g.gid = m.gid " +
                "WHERE uid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);

            ResultSet queryResult = con.executeQuery();
            List<GroupChat> groupChats = new ArrayList<>();
            while (queryResult.next()) {
                groupChats.add(new GroupChat(queryResult));
            }
            return groupChats;
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
            return null;
        }
    }

}
