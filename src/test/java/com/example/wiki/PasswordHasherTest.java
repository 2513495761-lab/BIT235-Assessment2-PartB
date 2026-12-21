package com.example.wiki;

import com.example.wiki.util.PasswordHasher;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * Unit tests for PasswordHasher: the stored value must never be the plain
 * password, a correct password must verify, and a wrong password must fail.
 */
class PasswordHasherTest {

    @Test
    void hashDoesNotContainThePlainPassword() {
        String stored = PasswordHasher.hash("secret123");
        assertNotEquals("secret123", stored);
        assertFalse(stored.contains("secret123"), "hash must not contain the password");
        assertTrue(stored.contains(":"), "hash has the form salt:derivedKey");
    }

    @Test
    void verifyAcceptsTheCorrectPasswordAndRejectsAWrongOne() {
        String stored = PasswordHasher.hash("secret123");
        assertTrue(PasswordHasher.verify("secret123", stored));
        assertFalse(PasswordHasher.verify("secret124", stored));
    }

    @Test
    void samePasswordGetsADifferentHashEachTimeBecauseOfTheRandomSalt() {
        String first = PasswordHasher.hash("123");
        String second = PasswordHasher.hash("123");
        assertNotEquals(first, second);
    }
}
