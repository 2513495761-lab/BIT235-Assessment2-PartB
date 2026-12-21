package com.example.wiki.config;

import com.example.wiki.model.Article;
import com.example.wiki.model.Category;
import com.example.wiki.repository.ArticleRepository;
import com.example.wiki.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * DataSeeder fills the in-memory repositories with sample content the first
 * time the application starts, so the wiki is not empty when it is opened.
 * (The test admin account with username 1 and password 1 is created by
 * AdminRepository itself.)
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ArticleRepository articleRepository;

    public DataSeeder(CategoryRepository categoryRepository, ArticleRepository articleRepository) {
        this.categoryRepository = categoryRepository;
        this.articleRepository = articleRepository;
    }

    @Override
    public void run(String... args) {
        if (categoryRepository.isEmpty()) {
            seedCategories();
        }
        if (articleRepository.isEmpty()) {
            seedArticles();
        }
    }

    /** Creates three starter categories and returns nothing (they are stored by the repository). */
    private void seedCategories() {
        categoryRepository.save(new Category(null, "Programming",
                "Java, Spring Boot and web development notes."));
        categoryRepository.save(new Category(null, "Study Skills",
                "Time management, revision and exam tips for busy students."));
        categoryRepository.save(new Category(null, "Campus Life",
                "Clubs, events, libraries and everyday life around the campus."));
    }

    /** Creates seven sample articles with different dates. */
    private void seedArticles() {
        LocalDateTime now = LocalDateTime.now();

        // --- Programming (category id 1) ---
        articleRepository.save(new Article(null, "Getting Started with Spring Boot",
                "Spring Boot makes it easy to create a stand-alone web application with very little configuration. "
                        + "A new project starts from Spring Initializr with three common dependencies: Spring Web, "
                        + "Thymeleaf and DevTools. The main class is annotated with @SpringBootApplication and a single "
                        + "run of 'mvn spring-boot:run' starts an embedded Tomcat server on port 8080. In this wiki "
                        + "project the controller receives the request, the service applies the business rules and "
                        + "the repository stores the data in memory.",
                1L, now.minusDays(9), now.minusDays(9)));

        articleRepository.save(new Article(null, "Understanding the MVC Pattern",
                "In a Spring MVC application the browser request first reaches the Controller. The Controller decides "
                        + "what to do, calls a Service when there is business logic to apply, and then returns the name "
                        + "of a Thymeleaf template (the View). The Model is the data the Controller passes to the View. "
                        + "Keeping these responsibilities separate makes the code easier to test, easier to read and "
                        + "easier to change: the repository can be replaced by a database without touching the controller.",
                1L, now.minusDays(5), now.minusDays(5)));

        articleRepository.save(new Article(null, "Building a Form with Thymeleaf",
                "Thymeleaf lets HTML templates talk to the Model. A form uses th:action to set the target URL and "
                        + "method=\"post\" to send the data, while th:field binds an input to a field of the model "
                        + "object. On the server side @ModelAttribute reads the form data back. Helper attributes such "
                        + "as th:href build links that always include the right context path, and th:text escapes every "
                        + "value by default, which is a simple and effective protection against cross-site scripting.",
                1L, now.minusDays(1), now.minusDays(1)));

        // --- Study Skills (category id 2) ---
        articleRepository.save(new Article(null, "Five Ways to Prepare for Exams",
                "Start early and spread your revision over several short sessions instead of one long night. Write "
                        + "a list of topics and mark each one red, amber or green. Practise past papers under exam "
                        + "conditions, then read the marking guide carefully. Explain a difficult topic out loud to a "
                        + "friend - if you can teach it, you know it. Finally, protect your sleep: memory is consolidated "
                        + "overnight, and a tired brain remembers much less than a rested one.",
                2L, now.minusDays(4), now.minusDays(4)));

        articleRepository.save(new Article(null, "Time Management for Busy Students",
                "The simplest plan that works is a weekly list. Write down every deadline for the next seven days, "
                        + "estimate how long each task will take, then block time in your calendar. Start with the "
                        + "hardest task while your concentration is fresh. Switch off notifications for 25 minutes at a "
                        + "time and take a short break afterwards. Remember to leave a little slack: unexpected problems "
                        + "are normal, so a plan with no room for them is not really a plan.",
                2L, now.minusDays(2), now.minusDays(2)));

        // --- Campus Life (category id 3) ---
        articleRepository.save(new Article(null, "Welcome to the New Semester",
                "The new semester brings new units, new classmates and the chance to start fresh. Drop by the student "
                        + "centre to check your timetable and pick up a campus map. Every unit has a Moodle page with "
                        + "the assessment calendar - read it in the first week so nothing surprises you later. Look out "
                        + "for the club stalls in the courtyard: joining one activity is the easiest way to meet people "
                        + "who share your interests. We are glad to have you here.",
                3L, now.minusDays(6), now.minusDays(6)));

        articleRepository.save(new Article(null, "A Short Guide to the Campus Library",
                "The library is more than a room full of books. The upper floor has quiet study desks and group rooms "
                        + "that can be booked at the help desk. The library website gives you access to journals, e-books "
                        + "and past exam papers. If you are not sure where to start with a research question, ask one of "
                        + "the librarians - they can show you how to find reliable sources and how to reference them "
                        + "properly. Good luck with your studies!",
                3L, now.minusDays(12), now.minusDays(12)));
    }
}
