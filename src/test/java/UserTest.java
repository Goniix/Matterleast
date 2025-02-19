import org.junit.Test;
import pojo.User;

import static org.junit.Assert.*;

public class UserTest {
    @Test
    public void testEmptyFields() {
        User user = new User(null,null,null,null);
        assertTrue(user.anyFieldEmpty());
        user = new User("","","","");
        assertTrue(user.anyFieldEmpty());
        user = new User("","sample","sample","sample");
        assertTrue(user.anyFieldEmpty());
        user = new User("sample","sample","sample","sample");
        assertFalse(user.anyFieldEmpty());
    }
}
