package com.example.library.repository;

import com.example.library.model.User;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class UserRepository {
    private final Map<String, User> users = new HashMap<>();

    public UserRepository() {
        users.put("admin", new User("admin", "admin@library.com", Arrays.asList("ADMIN", "LIBRARIAN", "STUDENT"), true));
        users.put("librarian", new User("librarian", "librarian@library.com", Arrays.asList("LIBRARIAN", "STUDENT"), true));
        users.put("student", new User("student", "student@library.com", List.of("STUDENT"), true));
        users.put("guest", new User("guest", "guest@library.com", List.of("GUEST"), true));
    }

    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    public Optional<User> findByUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }
}
