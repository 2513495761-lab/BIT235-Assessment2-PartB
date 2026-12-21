package com.example.wiki.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * WebConfig registers the LoginInterceptor so that every URL under /admin
 * (and /admin itself) is checked for a logged-in session before it can be
 * reached. Public pages (/ , /articles, /categories, /login) are not affected.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor())
                .addPathPatterns("/admin", "/admin/**");
    }
}
