package com.example.wiki;

import com.example.wiki.model.Admin;
import com.example.wiki.repository.AdminRepository;
import com.example.wiki.service.AuthService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * Unit tests for AuthService / AdminRepository: the test admin (1 / 1) must be
 * able to log in, wrong details must be rejected, and the admin password must
 * be stored as a hash (not plain text).
 */
class AuthServiceTest {

    private final AuthService authService = new AuthService(new AdminRepository());

    @Test
    void testAdminCanLogInWithUsername1AndPassword1() {
        assertTrue(authService.authenticate("1", "1").isPresent());
    }

    @Test
    void wrongPasswordIsRejected() {
        assertTrue(authService.authenticate("1", "wrong").isEmpty());
    }

    @Test
    void unknownUsernameIsRejected() {
        assertTrue(authService.authenticate("nobody", "1").isEmpty());
    }

    @Test
    void adminPasswordIsStoredAsAHashNotAsPlainText() {
        Admin admin = new AdminRepository().findByUsername("1").orElseThrow();
        assertNotEquals("1", admin.getPasswordHash(), "password must not be stored as plain text");
        assertTrue(admin.getPasswordHash().contains(":"));
    }
}
