
package com.cms.service;

import java.sql.SQLException;

import com.cms.dao.UserDao;
import com.cms.dao.UserDaoImpl;
import com.cms.exceptions.DuplicateResourceException;
import com.cms.exceptions.ResourceNotFoundException;
import com.cms.model.User;
import com.cms.util.PasswordUtil;

public class UserService {

    private final UserDao userDao;

    public UserService() {
        userDao = new UserDaoImpl();
    }

    // Register a new user
    public boolean registerUser(User user) throws SQLException {

        if (user == null) {
            throw new IllegalArgumentException(
                    "User cannot be null");
        }

        if (user.getFullName() == null
                || user.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Full name is required");
        }

        if (user.getEmail() == null
                || user.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Email is required");
        }

        if (user.getPassword() == null
                || user.getPassword().length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters");
        }

        String normalizedEmail = user.getEmail().trim().toLowerCase(java.util.Locale.ROOT);
        if (normalizedEmail.endsWith("@admin.com") || normalizedEmail.endsWith("@staff.com")) {
            throw new IllegalArgumentException("Privileged email domains cannot self-register.");
        }
        user.setEmail(normalizedEmail);
        user.setRole("USER");

        // Check whether email already exists
        User existingUser =
                userDao.findByEmail(user.getEmail());

        if (existingUser != null) {
            throw new DuplicateResourceException(
                    "Email is already registered");
        }

        // Hash password before saving
        String hashedPassword =
                PasswordUtil.hashPassword(user.getPassword());

        user.setPassword(hashedPassword);

        return userDao.save(user);
    }

    // Login validation
    public User loginUser(String email, String password)
            throws SQLException {

        if (email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {
            return null;
        }

        User user = userDao.findByEmail(email.trim());

        if (user == null || !user.isActive()) {
            return null;
        }

        boolean validPassword = PasswordUtil.verifyPassword(
                password, user.getPassword());

        if (validPassword) {
            return user;
        }

        return null;
    }

    // Find user by email
    public User findByEmail(String email) throws SQLException {

        if (email == null || email.trim().isEmpty()) {
            return null;
        }

        User user = userDao.findByEmail(email.trim());

        if (user == null) {
            throw new ResourceNotFoundException(
                    "User not found with email: " + email);
        }

        return user;
    }

    // Find user by ID
    public User findById(int userId) throws SQLException {

        if (userId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid user ID");
        }

        User user = userDao.findById(userId);

        if (user == null) {
            throw new ResourceNotFoundException(
                    "User not found with ID: " + userId);
        }

        return user;
    }
}
