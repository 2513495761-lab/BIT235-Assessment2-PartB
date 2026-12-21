package com.example.wiki.util;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * PasswordHasher is a small utility that turns a plain-text password into a
 * salted one-way hash, and can check a typed password against a stored hash.
 *
 * WHY HASHING?
 *   - Hashing is one-way: the original password cannot be recovered from the
 *     hash, so if the admin table is ever leaked nobody learns the password.
 *   - A random SALT (16 bytes) is created for every password and stored with
 *     the hash. The same password therefore produces a different hash every
 *     time, which defeats precomputed "rainbow table" attacks.
 *   - PBKDF2 with 65,536 iterations is deliberately slow, making brute-force
 *     guessing of weak passwords expensive.
 *
 * HOW THE CHECK WORKS:
 *   hash() stores  "base64(salt):base64(derivedKey)".
 *   verify() splits the stored value, re-runs PBKDF2 on the typed password
 *   with that salt, and compares the two byte arrays in constant time
 *   (MessageDigest.isEqual) so timing cannot leak information.
 */
public final class PasswordHasher {

    private static final String ALGORITHM = "PBKDF2WithHmacSHA256";
    private static final int ITERATIONS = 65536;
    private static final int KEY_LENGTH_BITS = 256;
    private static final int SALT_BYTES = 16;
    private static final String SEPARATOR = ":";

    /** Utility class - no instances needed. */
    private PasswordHasher() {
    }

    /**
     * Hashes a plain-text password with a new random salt.
     *
     * @param rawPassword the password in plain text
     * @return "base64(salt):base64(hash)"
     */
    public static String hash(String rawPassword) {
        byte[] salt = new byte[SALT_BYTES];
        new SecureRandom().nextBytes(salt);
        byte[] derived = pbkdf2(rawPassword.toCharArray(), salt);
        return Base64.getEncoder().encodeToString(salt)
                + SEPARATOR
                + Base64.getEncoder().encodeToString(derived);
    }

    /**
     * Checks whether a typed password matches a stored hash.
     *
     * @param rawPassword the password the user typed on the login form
     * @param storedHash  the value stored in the admin record
     * @return true when the password is correct
     */
    public static boolean verify(String rawPassword, String storedHash) {
        if (rawPassword == null || storedHash == null) {
            return false;
        }
        String[] parts = storedHash.split(SEPARATOR);
        if (parts.length != 2) {
            return false;
        }
        try {
            byte[] salt = Base64.getDecoder().decode(parts[0]);
            byte[] expected = Base64.getDecoder().decode(parts[1]);
            byte[] actual = pbkdf2(rawPassword.toCharArray(), salt);
            // Constant-time comparison: does not stop at the first different byte.
            return MessageDigest.isEqual(expected, actual);
        } catch (IllegalArgumentException e) {
            // Malformed stored hash - treat as a failed check.
            return false;
        }
    }

    /** Runs PBKDF2-HMAC-SHA256 and returns the derived key bytes. */
    private static byte[] pbkdf2(char[] password, byte[] salt) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password, salt, ITERATIONS, KEY_LENGTH_BITS);
            SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGORITHM);
            return factory.generateSecret(spec).getEncoded();
        } catch (Exception e) {
            throw new IllegalStateException("Password hashing failed", e);
        }
    }
}
