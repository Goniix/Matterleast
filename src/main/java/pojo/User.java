package pojo;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

public class User {
    private final String uid;
    private final String pseudo;
    private final String email;
    private final String password;
    private final int iid;

    /**
     * Builds a new user using current ResultSet line
     *
     * @param set Supplied set
     * @throws SQLException Invalid Set
     */
    public User(ResultSet set) throws SQLException {
        this(set.getString("uid"), set.getString("pseudo"), set.getString("email"), set.getString("password"), set.getInt("iid"));
    }

    public User(String uid, String pseudo, String email, String password, int iid) {
        this.uid = uid;
        this.pseudo = pseudo;
        this.email = email;
        this.password = password;
        this.iid = iid;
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

    public int getIid() {
        return iid;
    }

    public boolean anyFieldEmpty() {
        return (uid == null || uid.isEmpty()) || (pseudo == null || pseudo.isEmpty()) || (email == null || email.isEmpty()) || (password == null || password.isEmpty());
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof User user))
            return false;
        return Objects.equals(uid, user.uid) && Objects.equals(pseudo, user.pseudo) && Objects.equals(email, user.email) && Objects.equals(password, user.password);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uid, pseudo, email, password);
    }

    @Override
    public String toString() {
        return "User{" + "uid='" + uid + '\'' + ", pseudo='" + pseudo + '\'' + ", email='" + email + '\'' + ", password='" + password + '\'' + '}';
    }
}
