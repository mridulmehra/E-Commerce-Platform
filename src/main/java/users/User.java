package users;

public class User {
    protected final int id;
    protected String name;
    protected String email;
    protected String password;

    public User(int id, String name, String email, String password) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Name required");
        if (email == null || email.isEmpty()) throw new IllegalArgumentException("Email required");
        if (password == null || password.isEmpty()) throw new IllegalArgumentException("Password required");
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Name required");
        this.name = name;
    }

    public void setEmail(String email) {
        if (email == null || email.isEmpty()) throw new IllegalArgumentException("Email required");
        this.email = email;
    }

    public void setPassword(String password) {
        if (password == null || password.isEmpty()) throw new IllegalArgumentException("Password required");
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}