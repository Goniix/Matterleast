package iutinfo.backleast.backleast.model;


import org.json.JSONObject;

public record User(String UID, String pseudo) {

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("UID", UID);
        json.put("pseudo", pseudo);
        return json;
    }

    @Override
    public String toString() {
        return toJson().toString();
    }
}
