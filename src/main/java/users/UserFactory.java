package users;

public class UserFactory {
    public static User createUser(int id, String name, String email, String password) {
        return new User(id, name, email, password);
    }
}