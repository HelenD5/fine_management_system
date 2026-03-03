package main;

import java.util.ArrayList;
import java.util.List;
import model.*;

public class AuthService {
    private List<User> users = new ArrayList<>();
    private int nextId = 1;

    // Register Admin or Cashier
    public void register(String username, String password, String role) {
        User user = null;
        switch(role) {
            case "Admin":
                user = new Admin(nextId++, username, password);
                break;
            case "Cashier":
                user = new Cashier(nextId++, username, password);
                break;
            default:
                System.out.println("Invalid role! Use registerStudent() for Students.");
                return;
        }
        users.add(user);
        System.out.println(role + " registered successfully!");
    }

    // Register Student (no balance input)
    public void registerStudent(String username, String password, String name, String course) {
        User user = new Student(nextId++, username, password, name, course);
        users.add(user);
        System.out.println("Student registered successfully!");
    }

    // Login
    public User login(String username, String password) {
        for(User u : users) {
            if(u.getUsername().equals(username) && u.getPassword().equals(password)) {
                System.out.println("Login successful as " + u.getRole());
                return u;
            }
        }
        System.out.println("Login failed!");
        return null;
    }
}