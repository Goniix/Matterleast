package iutinfo.backleast.backleast.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GroupChat(@JsonProperty("gid") String gid, @JsonProperty("uid") String uid,
                        @JsonProperty("name") String name) {
}
