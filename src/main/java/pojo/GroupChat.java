package pojo;


import java.sql.ResultSet;
import java.sql.SQLException;

public class GroupChat {

    private final String gid;
    private final String ownerUid;
    private final String groupName;

    public GroupChat(String gid, String uid, String name) {
        this.gid = gid;
        this.ownerUid = uid;
        this.groupName = name;
    }

    public GroupChat(ResultSet rs) throws SQLException {
        this.gid = rs.getString("gid");
        this.ownerUid = rs.getString("owner_uid");
        this.groupName = rs.getString("group_name");
    }

    public String getGid() {
        return gid;
    }

    public String getOwnerUid() {
        return ownerUid;
    }

    public String getGroupName() {
        return groupName;
    }
}
