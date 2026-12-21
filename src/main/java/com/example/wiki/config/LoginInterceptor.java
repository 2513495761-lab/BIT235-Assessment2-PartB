package com.example.wiki.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * LoginInterceptor protects the admin area. Before a request to /admin/** is
 * handled by a controller, Spring calls preHandle(). If the session does not
 * contain a logged-in admin, the visitor is redirected to the login page and
 * the controller method never runs.
 *
 * The session is looked up with getSession(false) so that we do NOT create a
 * new empty session for anonymous visitors.
 */
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        // getSession(false): return the existing session, or null if there is none.
        var session = request.getSession(false);

        if (session == null || session.getAttribute("loggedInAdmin") == null) {
            // Not logged in: send the visitor to the login page.
            response.sendRedirect(request.getContextPath() + "/login");
            return false;   // stop here - do not call the controller
        }

        // Logged in: allow the request to continue.
        return true;
    }
}
