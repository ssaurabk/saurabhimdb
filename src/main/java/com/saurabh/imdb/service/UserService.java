package com.saurabh.imdb.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.saurabh.imdb.entity.User;
import com.saurabh.imdb.exception.UserNotFoundException;
import com.saurabh.imdb.repository.UserRepository;

@Service
/** Service layer for managing {@link User} lifecycle and password checks. */
public class UserService {

    private final UserRepository userRepository;

    /** Creates the service with required repository. */
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // POST - Create a new user
    /** Creates a new user after email uniqueness validation. */
    public User createUser(User user) {
        // Check if email already exists
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("User with email " + user.getEmail() + " already exists");
        }
        return userRepository.save(user);
    }

    // GET - Get user by email ID
    /** Returns a user by email or throws if not found. */
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));
    }

    // GET - Get all users
    /** Returns all users. */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // PUT - Update user by email ID (full update)
    /** Performs a full update of a user identified by email. */
    @Transactional
    public User updateUserByEmail(String email, User updatedUser) {
        User existingUser = getUserByEmail(email);
        
        // Check if the new email is different and already exists
        if (!email.equals(updatedUser.getEmail()) && userRepository.existsByEmail(updatedUser.getEmail())) {
            throw new RuntimeException("User with email " + updatedUser.getEmail() + " already exists");
        }
        
        // Update all fields
        existingUser.setName(updatedUser.getName());
        existingUser.setDob(updatedUser.getDob());
        existingUser.setPassword(updatedUser.getPlainPassword()); // This will trigger encryption
        
        return userRepository.save(existingUser);
    }

    // PATCH - Partial update user by email ID
    /** Applies partial updates to a user identified by email. */
    @Transactional
    public User patchUserByEmail(String email, Map<String, Object> updates) {
        User existingUser = getUserByEmail(email);
        
        for (Map.Entry<String, Object> entry : updates.entrySet()) {
            String field = entry.getKey();
            Object value = entry.getValue();
            
            switch (field) {
                case "name":
                    if (value != null) {
                        existingUser.setName((String) value);
                    }
                    break;
                case "email":
                    if (value != null) {
                        String newEmail = (String) value;
                        if (!email.equals(newEmail) && userRepository.existsByEmail(newEmail)) {
                            throw new RuntimeException("User with email " + newEmail + " already exists");
                        }
                        existingUser.setEmail(newEmail);
                    }
                    break;
                case "dob":
                    if (value != null) {
                        existingUser.setDob((LocalDate) value);
                    }
                    break;
                case "password":
                    if (value != null) {
                        existingUser.setPassword((String) value); // This will trigger encryption
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unknown field: " + field);
            }
        }
        
        return userRepository.save(existingUser);
    }

    // DELETE - Delete user by email ID
    /** Deletes a user by email. */
    @Transactional
    public void deleteUserByEmail(String email) {
        User user = getUserByEmail(email);
        userRepository.delete(user);
    }

    // Check if user exists by email
    /** Checks whether a user with the given email exists. */
    public boolean userExistsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    // Verify user password
    /** Verifies a plain password for the user with the given email. */
    public boolean verifyUserPassword(String email, String plainPassword) {
        User user = getUserByEmail(email);
        return user.checkPassword(plainPassword);
    }
}
