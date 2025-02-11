package iutinfo.backleast.backleast.model;


import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public record MLUser(@JsonProperty("uid") String uid, @JsonProperty("pseudo") String pseudo,
                     @JsonProperty("email") String email, @JsonProperty("password") String password) {
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof MLUser(String uid1, String pseudo1, String email1, String password1))) return false;
        return Objects.equals(uid(), uid1) && Objects.equals(email(), email1) && Objects.equals(pseudo(), pseudo1) && Objects.equals(password(), password1);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uid(), pseudo(), email(), password());
    }
}
