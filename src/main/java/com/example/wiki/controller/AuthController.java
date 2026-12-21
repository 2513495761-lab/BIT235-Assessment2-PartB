package com.example.wiki.controller;

import com.example.wiki.model.Admin;
import com.example.wiki.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * AuthController handles logging in and logging out.
 * On a successful login the username is stored in the HTTP SESSION under the
 * key "loggedInAdmin". Spring keeps the session alive across requests (via the
 * JSESSIONID cookie), so the admin stays logged in while browsing the site.
 */
@Controller
public class AuthController {

    /** Session attribute name that means "this visitor is logged in as admin". */
    public static final String SESSION_ADMIN = "loggedInAdmin";

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /** Shows the login form. If already logged in, go straight to the admin area. */
    @GetMapping("/login")
    public String showLoginPage(HttpSession session) {
        if (session.getAttribute(SESSION_ADMIN) != null) {
            return "redirect:/admin";
        }
        return "login";
    }

    /**
     * Handles the login form submission.
     * Checks the username and password (through AuthService) and, when they
     * are correct, stores the username in the session and redirects to /admin.
     */
    @PostMapping("/login")
    public String login(@RequestParam(name = "username", required = false) String username,
                        @RequestParam(name = "password", required = false) String password,
                        HttpSession session, Model model) {

        Optional<Admin> admin = authService.authenticate(username, password);

        if (admin.isPresent()) {
            // Login succeeded: remember the admin in the session.
            session.setAttribute(SESSION_ADMIN, admin.get().getUsername());
            return "redirect:/admin";
        }

        // Login failed: show the form again with a friendly error message.
        model.addAttribute("error", "Invalid username or password. Please try again.");
        model.addAttribute("username", username);
        return "login";
    }

    /** Logs out by destroying the whole session, then returns to the home page. */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
