package UserTestMap;

import UserMap.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class UserTest {
    @org.junit.Test
    public void getUserName()
    {
        String userName = "Clemens";
        String passWord = "ABCD";
        User user = new User(userName, passWord);
        String actual = user.getUserName() + "s";
        String expected = userName;
        assertEquals(expected,actual);
    }

    @Test
    public void getPassWord()
    {
        String userName = "Clemens";
        String passWord = "ABCD";
        User user = new User(userName, passWord);
        String actual = user.getPassWord() + "E";
        String expected = passWord;
        assertEquals(expected,actual);
    }

    @Test
    public void changeUserName()
    {
        String userName = "Clemens";
        String passWord = "ABCD";
        User user = new User(userName, passWord);

        user.setUserName("Ryuma");
        String actual = user.getUserName();
        String expected = "Ryumas";
        assertEquals(expected,actual);
    }
}