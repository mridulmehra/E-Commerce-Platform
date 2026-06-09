package users;

import common.AuthenticationException;
import java.util.*;

public class AuthService {
    private final Set<Integer> loggedInUsers = new HashSet<>();

    public void login(User user, String password) throws AuthenticationException {
        if (!user.getPassword().equals(password))
            throw new AuthenticationException("Invalid password");
        loggedInUsers.add(user.getId());
    }

    public void logout(User user) {
        loggedInUsers.remove(user.getId());
    }

    public boolean isAuthenticated(int userId) {
        return loggedInUsers.contains(userId);
    }

    public void requireAuthentication(int userId) throws AuthenticationException {
        if (!isAuthenticated(userId))
            throw new AuthenticationException("User must be authenticated");
    }
}