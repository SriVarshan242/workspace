package com.examly.springapp.Controller;

import com.examly.springapp.Model.*;
import com.examly.springapp.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/ ")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userService.emailExists(user.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists.");
        }
        if (userService.usernameExists(user.getUsername())) {
            return ResponseEntity.badRequest().body("Username already taken.");
        }
        User newUser = userService.registerUser(user);
        return ResponseEntity.ok(newUser);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable Long id) {
        Optional<User> user = userService.getUserById(id);
        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}")
public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
    Optional<User> existingUserOptional = userService.getUserById(id);
    if (existingUserOptional.isEmpty()) {
        return ResponseEntity.notFound().build();
    }

    User existingUser = existingUserOptional.get();

    // Update the fields as needed
    existingUser.setUsername(updatedUser.getUsername());
    existingUser.setEmail(updatedUser.getEmail());
    existingUser.setPhoneNumber(updatedUser.getPhoneNumber());
    existingUser.setRole(updatedUser.getRole());
    existingUser.setActive(updatedUser.isActive());
    existingUser.setEmailVerified(updatedUser.isEmailVerified());
    existingUser.setLastLogin(updatedUser.getLastLogin());
    existingUser.setCreatedDate(updatedUser.getCreatedDate());

    // You can decide whether to allow password change here or not
    existingUser.setPasswordHash(updatedUser.getPasswordHash());

    User savedUser = userService.updateUser(existingUser);
    return ResponseEntity.ok(savedUser);
}

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully.");
    }
}