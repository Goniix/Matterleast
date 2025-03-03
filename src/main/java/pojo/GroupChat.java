package pojo;


import java.sql.ResultSet;
import java.sql.SQLException;

public class GroupChat {

    private final String gid;
    private final String ownerUid;
    private final String iid;
    private final String groupName;
    private final Boolean isDM;

    public GroupChat(String gid, String uid, String iid, String name, Boolean isDM) {
        this.gid = gid;
        this.ownerUid = uid;
        this.iid = iid;
        this.groupName = name;
        this.isDM = isDM;
    }

    public GroupChat(ResultSet rs) throws SQLException {
        this.gid = rs.getString("gid");
        this.ownerUid = rs.getString("owner_uid");
        this.iid = rs.getString("iid");
        this.groupName = rs.getString("group_name");
        this.isDM = rs.getBoolean("isdm");
    }

    public String getGid() {
        return gid;
    }

    public String getOwnerUid() {
        return ownerUid;
    }

    public String getiid() {
        return iid;
    }

    public String getGroupName() {
        return groupName;
    }

    public Boolean getIsDM() {
        return isDM;
    }
}
