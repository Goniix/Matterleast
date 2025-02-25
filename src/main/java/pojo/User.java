package pojo;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

public class User {
    private final String uid;
    private final String pseudo;
    private final String email;
    private final String password;

    /**
     * Builds a new user using current ResultSet line
     *
     * @param set Supplied set
     * @throws SQLException Invalid Set
     */
    public User(ResultSet set) throws SQLException {
        this(set.getString("uid"),
                set.getString("pseudo"),
                set.getString("email"),
                set.getString("password"));
    }

    public User(String uid, String pseudo, String email, String password) {
        this.uid = uid;
        this.pseudo = pseudo;
        this.email = email;
        this.password = password;
    }

    public String getUid() {
        return uid;
    }

    public String getPseudo() {
        return pseudo;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public boolean anyFieldEmpty() {
        return (uid == null || uid.isEmpty()) ||
                (pseudo == null || pseudo.isEmpty()) ||
                (email == null || email.isEmpty()) ||
                (password == null || password.isEmpty());
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof User user)) return false;
        return Objects.equals(uid, user.uid) && Objects.equals(pseudo, user.pseudo) && Objects.equals(email, user.email) && Objects.equals(password, user.password);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uid, pseudo, email, password);
    }

    @Override
    public String toString() {
        return "User{" +
                "uid='" + uid + '\'' +
                ", pseudo='" + pseudo + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
