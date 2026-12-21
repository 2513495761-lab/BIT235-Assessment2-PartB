package com.example.wiki;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * WikiApplication is the entry point of the Spring Boot wiki application.
 * @SpringBootApplication turns on component scanning and auto-configuration,
 * so every controller, service and repository in this package and below is
 * found and wired together by Spring.
 */
@SpringBootApplication
public class WikiApplication {

    public static void main(String[] args) {
        SpringApplication.run(WikiApplication.class, args);
    }
}
