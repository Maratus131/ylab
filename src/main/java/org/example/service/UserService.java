package org.example.service;

import org.example.model.User;

import java.util.List;

public class UserService {
    private final List<User> users = List.of(
            new User("admin", "admin","admin"),
            new User("user", "user","user")
    );

    public User login(String username, String password) {
        return users.stream()
                .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }
}
