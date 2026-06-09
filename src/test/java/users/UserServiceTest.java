package users;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    @Test
    void registerUser() {
        UserService userService = new UserService();
        userService.registerUser("A","B","C");
        Assertions.assertFalse(userService.getAllUsers().isEmpty());
        Assertions.assertEquals(1,userService.getAllUsers().size());

    }
}