package iutinfo.backleast.backleast.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Message(@JsonProperty("content") String content, @JsonProperty("mid") String mid,
                      @JsonProperty("uid") String uid, @JsonProperty("gid") String gid,
                      @JsonProperty("date") String date) {
}
