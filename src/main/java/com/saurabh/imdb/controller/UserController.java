package com.saurabh.imdb.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.saurabh.imdb.entity.User;
import com.saurabh.imdb.service.UserService;

/**
 * REST controller for user registration, retrieval and updates.
 */
@RestController
@RequestMapping("api/users")
public class UserController {

    private final UserService userService;

    /**
     * Creates the controller with required dependencies.
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // POST - Create a new user
    @PostMapping("v1")
    /**
     * Creates a new user.
     */
    public ResponseEntity<User> createUser(@RequestBody User user) {
        try {
            User createdUser = userService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // GET - Get user by email ID
    @GetMapping("v1/email/{email}")
    /**
     * Retrieves a user by email.
     */
    public ResponseEntity<User> getUserByEmail(@PathVariable String email) {
        try {
            User user = userService.getUserByEmail(email);
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Get all users
    @GetMapping("v1")
    /** Returns all users. */
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    // PUT - Update user by email ID (full update)
    @PutMapping("v1/email/{email}")
    /**
     * Fully updates a user by email.
     */
    public ResponseEntity<User> updateUserByEmail(@PathVariable String email, @RequestBody User updatedUser) {
        try {
            User user = userService.updateUserByEmail(email, updatedUser);
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // PATCH - Partial update user by email ID
    @PatchMapping("v1/email/{email}")
    /**
     * Partially updates a user by email with the provided fields.
     */
    public ResponseEntity<User> patchUserByEmail(@PathVariable String email, @RequestBody Map<String, Object> updates) {
        try {
            User user = userService.patchUserByEmail(email, updates);
            return ResponseEntity.ok(user);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE - Delete user by email ID
    @DeleteMapping("v1/email/{email}")
    /** Deletes a user by email. */
    public ResponseEntity<Void> deleteUserByEmail(@PathVariable String email) {
        try {
            userService.deleteUserByEmail(email);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Check if user exists by email
    @GetMapping("v1/exists/email/{email}")
    /** Checks whether a user with the given email exists. */
    public ResponseEntity<Boolean> userExistsByEmail(@PathVariable String email) {
        boolean exists = userService.userExistsByEmail(email);
        return ResponseEntity.ok(exists);
    }

    // POST - Verify user password
    @PostMapping("v1/verify-password")
    /** Verifies a user's password by email. */
    public ResponseEntity<Boolean> verifyUserPassword(@RequestParam String email, @RequestParam String password) {
        try {
            boolean isValid = userService.verifyUserPassword(email, password);
            return ResponseEntity.ok(isValid);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
