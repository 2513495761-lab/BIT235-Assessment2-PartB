package com.example.wiki.repository;

import com.example.wiki.model.Admin;
import com.example.wiki.util.PasswordHasher;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * AdminRepository is the REPOSITORY (data access) layer for admin accounts.
 * For this assignment the data is kept in an in-memory HashMap instead of a
 * real database - the Repository interface hides that detail from the rest of
 * the application, so switching to JDBC/JPA later would only change this class.
 *
 * On start-up it also creates the required TEST ACCOUNT: username "1",
 * password "1", stored as a salted PBKDF2 hash (never plain text).
 */
@Repository
public class AdminRepository {

    /** In-memory "admin table": id -> Admin. */
    private final Map<Long, Admin> admins = new ConcurrentHashMap<>();

    /** Generates unique ids for new rows. */
    private final AtomicLong idSequence = new AtomicLong(0);

    public AdminRepository() {
        // Test record required by the assessment (username 1 / password 1).
        // The password is hashed immediately, exactly like any other admin.
        Admin testAdmin = new Admin(null, "1", PasswordHasher.hash("1"));
        save(testAdmin);
    }

    /**
     * Saves (inserts or updates) an admin.
     *
     * @param admin the admin to save
     * @return the saved admin, with its id set
     */
    public Admin save(Admin admin) {
        if (admin.getId() == null) {
            admin.setId(idSequence.incrementAndGet());
        }
        admins.put(admin.getId(), admin);
        return admin;
    }

    /** Looks an admin up by username (used by the login check). */
    public Optional<Admin> findByUsername(String username) {
        if (username == null) {
            return Optional.empty();
        }
        return admins.values().stream()
                .filter(admin -> admin.getUsername().equals(username))
                .findFirst();
    }

    /** Returns all admin accounts. */
    public List<Admin> findAll() {
        return new ArrayList<>(admins.values());
    }
}
