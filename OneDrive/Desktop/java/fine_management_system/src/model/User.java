package model;

public abstract class User {
    protected int userId;
    protected String username;
    protected String password;
    protected String role;

    public User(int userId, String username, String password, String role) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getRole() { return role; }
    public String getUsername() { return username; }
    public int getUserId() { return userId; }

    // ✅ Add this getter
    public String getPassword() { 
        return password; 
    }
}