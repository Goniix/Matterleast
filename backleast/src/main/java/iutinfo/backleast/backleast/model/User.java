package iutinfo.backleast.backleast.model;


import org.json.JSONObject;

public record User(String uid, String pseudo, String email, String password) {

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("uid", uid);
        json.put("pseudo", pseudo);
        json.put("email", email);
        json.put("password", password);
        return json;
    }

    @Override
    public String toString() {
        return toJson().toString();
    }
}
