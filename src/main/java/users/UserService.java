package users;

import common.ValidationException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
    private final Map<Integer, User> users = new HashMap<>();
    private int nextId = 1;

    public User registerUser(String name, String email, String password) {
        try {
            User user = UserFactory.createUser(nextId++, name, email, password);
            users.put(user.getId(), user);
            return user;
        } catch (IllegalArgumentException e) {
            throw new ValidationException(e.getMessage());
        }
    }

    public void updateUser(int id, String name, String email, String password) {
        User user = users.get(id);
        if (user == null) throw new ValidationException("User not found");
        try {
            user.setName(name);
            user.setEmail(email);
            user.setPassword(password);
        } catch (IllegalArgumentException e) {
            throw new ValidationException(e.getMessage());
        }
    }

    public boolean deleteUser(int id) {
        if (!users.containsKey(id)) throw new ValidationException("User not found");
        users.remove(id);
        return true;
    }

    public User getUser(int id) {
        User user = users.get(id);
        if (user == null) throw new ValidationException("User not found");
        return user;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
}