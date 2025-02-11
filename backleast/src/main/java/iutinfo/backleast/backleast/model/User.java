package iutinfo.backleast.backleast.model;


import com.fasterxml.jackson.annotation.JsonProperty;
import org.json.JSONObject;

public record User(@JsonProperty("uid") String uid, @JsonProperty("pseudo") String pseudo,
                   @JsonProperty("email") String email, @JsonProperty("password") String password) {

}
