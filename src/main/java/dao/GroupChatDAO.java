package dao;

import org.intellij.lang.annotations.Language;
import pojo.GroupChat;
import pojo.User;
import utils.Connector;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupChatDAO {

    public static int addGroupChat(GroupChat groupChat) {
        @Language("SQL") String sql = "INSERT INTO groupchat(owner_uid, iid, group_name, isdm) VALUES (?, ?, ?, ?) RETURNING gid";

        try (Connector con = new Connector(sql)) {
            con.setString(1, groupChat.getOwnerUid());
            con.setInt(2, groupChat.getiid());
            con.setString(3, groupChat.getGroupName());
            con.setBoolean(4, groupChat.getIsDM());

            ResultSet set = con.executeQuery();
            if (set.next()) {
                return set.getInt("gid");
            }
        } catch (Exception e) {
            System.out.println("addGroupChatFailed failed: " + e.getMessage());
        }
        return -1;
    }

    public static GroupChat getGroupChat(int gid) {
        @Language("SQL") String sql = "SELECT * FROM groupchat WHERE gid = ?";
        try (Connector con = new Connector(sql)) {
            con.setInt(1, gid);

            ResultSet set = con.executeQuery();
            if (set.next()) {
                return new GroupChat(set);
            }
        } catch (Exception e) {
            System.out.println("getGroupChat failed: " + e.getMessage());
        }
        return null;
    }

    public static boolean updateGroupChat(GroupChat groupChat, String userUid) {
        GroupChat oldGroupChat = getGroupChat(groupChat.getGid());
        if(oldGroupChat == null) {
            System.out.println("updateGroupChat failed: groupchat"+groupChat.getGid()+" not found");
            return false;
        }
        if(!oldGroupChat.getOwnerUid().equals(userUid)) {
            System.out.println("updateGroupChat failed: unauthorized");
            return false;
        }
        if(oldGroupChat.getIsDM()) {
            System.out.println("updateGroupChat failed: cannot edit DM");
            return false;
        }


        @Language("SQL") String sql = "UPDATE groupchat SET owner_uid = ?, iid = ? , group_name = ? WHERE gid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, groupChat.getOwnerUid());
            con.setInt(2, groupChat.getiid());
            con.setString(3, groupChat.getGroupName());
            con.setInt(4, groupChat.getGid());

            if (con.executeUpdate() > 0)
                return true;
        } catch (Exception e) {
            System.out.println("updateGroupChat failed: " + e.getMessage());
        }
        return false;
    }


    public static void addUserToGroupChat(String uid, int gid) {
        @Language("SQL") String sql = "INSERT INTO member_of VALUES (?, ?)";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);
            con.setInt(2, gid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("addUserToGroupChat failed: " + e.getMessage());
        }
    }

    public static void removeUserFROMGroupChat(String uid, String gid) {
        @Language("SQL") String sql = "DELETE FROM member_of WHERE uid = ? and gid = ?";

        try (Connector con = new Connector(sql)) {

            con.setString(1, uid);
            con.setString(2, gid);

            con.executeUpdate();
        } catch (Exception e) {
            System.out.println("removeUserFROMGroupChat failed: " + e.getMessage());
        }
    }

    public static Map<String, User> mapGroupchatUsers(String gid) {
        @Language("SQL") String sql = "SELECT us.uid, us.pseudo, us.email, us.password " + "FROM member_of AS memb INNER JOIN mluser AS us ON memb.uid = us.uid " + "WHERE gid = ?";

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
        @Language("SQL") String sql = "SELECT us.uid AS uid, us.pseudo AS pseudo " + "FROM member_of AS memb INNER JOIN mluser AS us ON memb.uid = us.uid " + "WHERE gid = ?";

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
        @Language("SQL") String sql = "SELECT * FROM member_of WHERE uid = ? and gid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);
            con.setInt(2, gid);

            ResultSet queryResult = con.executeQuery();
            return queryResult.next();
        } catch (Exception e) {
            System.out.println("userBelongsToGroupChat failed: " + e.getMessage());
            return false;
        }
    }

    public static List<GroupChat> getUserGroupChats(String uid) {
        @Language("SQL") String sql = "SELECT g.gid, g.owner_uid, g.iid, g.group_name, g.isdm FROM member_of AS m INNER JOIN groupchat AS g ON g.gid = m.gid WHERE uid = ? AND g.isdm = FALSE";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);

            ResultSet queryResult = con.executeQuery();
            List<GroupChat> groupChats = new ArrayList<>();
            while (queryResult.next()) {
                groupChats.add(new GroupChat(queryResult));
            }
            return groupChats;
        } catch (Exception e) {
            System.out.println("getUserGroupChats failed: " + e.getMessage());
            return null;
        }
    }

    public static GroupChat getDm(String uid1, String uid2) {
        @Language("SQL") String sql = "SELECT g.* " +
                "FROM groupchat AS g " +
                "WHERE g.isdm = TRUE " +
                "AND g.gid IN (" +
                "    SELECT m.gid " +
                "    FROM member_of AS m " +
                "    WHERE m.uid IN (?, ?) " +
                "    GROUP BY m.gid " +
                "    HAVING COUNT(DISTINCT m.uid) = 2 )";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid1);
            con.setString(2, uid2);

            ResultSet queryResult = con.executeQuery();
            if (queryResult.next()) {
                return new GroupChat(queryResult);
            }
        } catch (Exception e) {
            System.out.println("getDm failed: " + e.getMessage());
        }
        return null;
    }
    public static User getDmOtherUser(String uid, int gid) {
        @Language("SQL") String sql = "SELECT u.uid,u.iid,u.pseudo,u.email,u.password FROM mluser AS u INNER JOIN member_of AS m ON u.uid = m.uid WHERE m.uid <> ? AND m.gid = ?";

        try (Connector con = new Connector(sql)) {
            con.setString(1, uid);
            con.setInt(2, gid);

            ResultSet queryResult = con.executeQuery();
            if (queryResult.next()) {
                return new User(queryResult);
            }
        } catch (Exception e) {
            System.out.println("getDmOtherUser failed: " + e.getMessage());
        }
        return null;
    }


    public static int getGroupImage(int gid){
        @Language("SQL") String sql = "SELECT iid FROM groupchat WHERE gid = ?";

        try (Connector con = new Connector(sql)) {

            con.setInt(1, gid);
            ResultSet rs = con.executeQuery();

            if (rs.next()) {
                return rs.getInt("iid");
            }
            else {
                System.out.println("Couldn't find image for gid: " + gid);
            }
        } catch (Exception e) {
            System.out.println("getGroupImage failed: " + e.getMessage());
        }
        return 1;
    }
}
