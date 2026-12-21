package com.example.wiki.service;

import com.example.wiki.model.Admin;
import com.example.wiki.repository.AdminRepository;
import com.example.wiki.util.PasswordHasher;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * AuthService is the SERVICE layer for login. It contains the business rule
 * "are these credentials correct?": it looks the admin up by username and
 * checks the typed password against the STORED HASH with PasswordHasher.
 * The raw password is never stored or compared as plain text.
 */
@Service
public class AuthService {

    private final AdminRepository adminRepository;

    public AuthService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    /**
     * Tries to authenticate an admin.
     *
     * @param username    the username submitted from the login form
     * @param rawPassword the password submitted from the login form
     * @return the matching Admin when the credentials are valid,
     *         otherwise an empty Optional
     */
    public Optional<Admin> authenticate(String username, String rawPassword) {
        if (username == null || rawPassword == null) {
            return Optional.empty();
        }
        String name = username.trim();
        return adminRepository.findByUsername(name)
                .filter(admin -> PasswordHasher.verify(rawPassword, admin.getPasswordHash()));
    }
}
