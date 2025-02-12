package iutinfo.backleast.backleast.pojo;


import java.util.Objects;

public record User(String uid, String pseudo,
                   String email, String password) {
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof User(String uid1, String pseudo1, String email1, String password1))) return false;
        return Objects.equals(uid(), uid1) && Objects.equals(email(), email1) && Objects.equals(pseudo(), pseudo1) && Objects.equals(password(), password1);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uid(), pseudo(), email(), password());
    }
}
