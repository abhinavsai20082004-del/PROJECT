package com.smartparking.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import com.smartparking.models.User;

class UserServiceTest {

    private final UserService userService = new UserService();

    @Test
    void testRegisterUser() {
        try {
            // Generate a unique email to avoid duplicate constraint errors
            String uniqueEmail = "testuser_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";

            User user = new User();
            user.setName("Test User");
            user.setEmail(uniqueEmail);
            user.setPassword("password123");

            boolean registered = userService.registerUser(user);
            assertTrue(registered, "User should be registered successfully");

            // Try to log in right after registration
            User loggedInUser = userService.login(uniqueEmail, "password123");
            assertNotNull(loggedInUser, "Newly registered user should be able to login");
            assertEquals("Test User", loggedInUser.getName(), "User name should match");
            assertEquals("user", loggedInUser.getRole(), "Default role should be 'user'");

        } catch (Exception e) {
            fail("Exception while registering or logging in user: " + e.getMessage());
        }
    }

    @Test
    void testLoginWithInvalidCredentials() {
        try {
            User invalidUser = userService.login("nonexistent@example.com", "wrongpassword");
            assertNull(invalidUser, "Login should fail for invalid credentials");
        } catch (Exception e) {
            fail("Exception while testing invalid login: " + e.getMessage());
        }
    }

    @Test
    void testGetAllUsers() {
        try {
            List<User> users = userService.getAllUsers();
            assertNotNull(users, "User list should not be null");
            assertTrue(users.size() >= 0, "User list should return at least 0 users (never null)");
        } catch (Exception e) {
            fail("Exception while fetching users: " + e.getMessage());
        }
    }
}
