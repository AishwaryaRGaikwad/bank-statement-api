package com.bank.bank_statement_api.controller;

import com.bank.bank_statement_api.model.User;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private List<User> users = new ArrayList<>();
    private Long counter = 1L;

    // 1️⃣ Create
    @PostMapping
    public User createUser(@RequestBody User user) {
        user.setId(counter++);
        users.add(user);
        return user;
    }

    // 2️⃣ Read All
    @GetMapping
    public List<User> getAllUsers() {
        return users;
    }

    // 3️⃣ Read by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return users.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // 4️⃣ Update
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        for (User u : users) {
            if (u.getId().equals(id)) {
                u.setTitle(updatedUser.getTitle());
                u.setName(updatedUser.getName());
                u.setDob(updatedUser.getDob());
                u.setMobile(updatedUser.getMobile());
                return u;
            }
        }
        return null;
    }

    // 5️⃣ Delete
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        users.removeIf(u -> u.getId().equals(id));
        return "User deleted (ID: " + id + ")";
    }

    // 🔍 Search with Query Params
    @GetMapping("/search")
    public List<User> searchUser(@RequestParam(required = false) String name,
                                 @RequestParam(required = false) String mobile) {
        List<User> result = new ArrayList<>();
        for (User u : users) {
            boolean match = true;
            if (name != null && !u.getName().toLowerCase().contains(name.toLowerCase())) match = false;
            if (mobile != null && !u.getMobile().equals(mobile)) match = false;
            if (match) result.add(u);
        }
        return result;
    }
}
