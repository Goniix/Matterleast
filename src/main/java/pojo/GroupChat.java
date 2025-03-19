package pojo;


import java.sql.ResultSet;
import java.sql.SQLException;

public class GroupChat {

    private final Integer gid;
    private final String ownerUid;
    private final Integer iid;
    private final String groupName;
    private final Boolean isDM;

    public GroupChat(Integer gid, String uid, Integer iid, String name, Boolean isDM) {
        this.gid = gid;
        this.ownerUid = uid;
        this.iid = iid;
        this.groupName = name;
        this.isDM = isDM;
    }

    public GroupChat(ResultSet rs) throws SQLException {
        this.gid = rs.getInt("gid");
        this.ownerUid = rs.getString("owner_uid");
        this.iid = rs.getInt("iid");
        this.groupName = rs.getString("group_name");
        this.isDM = rs.getBoolean("isdm");
    }

    public int getGid() {
        return gid;
    }

    public String getOwnerUid() {
        return ownerUid;
    }

    public Integer getiid() {
        return iid;
    }



    public String getGroupName() {
        return groupName;
    }

    public Boolean getIsDM() {
        return isDM;
    }
}
