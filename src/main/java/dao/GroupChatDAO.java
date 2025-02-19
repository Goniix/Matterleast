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
import java.util.List;

public class GroupChatDAO {

    public static void addGroupChat(GroupChat groupChat) {
        @Language("SQL")
        String sql = "INSERT INTO groupchat VALUES (?, ?, ?)";

        try(Connector con = new Connector(sql)) {
            con.setString(1, groupChat.getGid());
            con.setString(2, groupChat.getOwnerUid());
            con.setString(3, groupChat.getGroupName());

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static GroupChat getGroupChat(String gid) {
        @Language("SQL") 
        String sql = "SELECT * FROM groupchat WHERE gid = ?";

        try(Connector con = new Connector(sql)) {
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

        try(Connector con = new Connector(sql)) {
            con.setString(1, gid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static void addUserToGroupChat(String uid, String gid) {
        @Language("SQL")
        String sql = "INSERT INTO member_of VALUES (?, ?)";

        try(Connector con = new Connector(sql)) {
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

        try(Connector con = new Connector(sql)) {
            
            con.setString(1, uid);
            con.setString(2, gid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
        }
    }

    public static List<User> getAllGroupChatUsers(String gid) {
        @Language("SQL")
        String sql = "SELECT * FROM member_of WHERE gid = ?";

        try(Connector con = new Connector(sql)) {
            
            con.setString(1, gid);

            ResultSet queryResult = con.executeQuery();
            List<User> users = new ArrayList<>();
            while (queryResult.next()) {
                users.add(UserDao.findById(queryResult.getString("uid")));
            }
            return users;
        } catch (Exception e) {
            System.out.println("Query failed: " + e.getMessage());
            return null;
        }

    }

    public static List<GroupChat> getAllThisUsersGroupChats(String uid) {
        @Language("SQL")
        String sql = "SELECT g.gid, g.owner_uid, g.group_name FROM member_of AS m INNER JOIN groupchat AS g ON g.gid = m.gid WHERE uid = ?";

        try(Connector con = new Connector(sql)) {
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
