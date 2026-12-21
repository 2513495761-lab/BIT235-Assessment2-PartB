package com.example.wiki.model;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * Admin is a MODEL class. It represents one row of the "admin" table:
 * an administrator account that is allowed to log in and manage the wiki.
 *
 * The password is NEVER stored as plain text. passwordHash holds a salted
 * PBKDF2 hash in the form "base64(salt):base64(hash)" produced by
 * com.example.wiki.util.PasswordHasher.
 */
public class Admin {

    private Long id;
    private String username;
    private String passwordHash;

    public Admin() {
    }

    public Admin(Long id, String username, String passwordHash) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
}
