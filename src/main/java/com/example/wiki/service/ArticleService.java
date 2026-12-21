package com.example.wiki.service;

import com.example.wiki.model.Article;
import com.example.wiki.repository.ArticleRepository;
import com.example.wiki.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * ArticleService is the SERVICE layer for articles. It contains the business
 * rules (validation, timestamps, sorting) and uses ArticleRepository and
 * CategoryRepository for data access. Controllers never touch the repositories
 * directly.
 */
@Service
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public ArticleService(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    /** All articles, newest first. */
    public List<Article> findAll() {
        return articleRepository.findAll();
    }

    /** The most recent articles (for the home page). */
    public List<Article> findRecent(int limit) {
        List<Article> all = articleRepository.findAll();
        if (all.size() <= limit) {
            return all;
        }
        return all.subList(0, limit);
    }

    /** Finds one article by id. */
    public Optional<Article> findById(Long id) {
        return articleRepository.findById(id);
    }

    /** All articles in a given category, newest first. */
    public List<Article> findByCategoryId(Long categoryId) {
        return articleRepository.findByCategoryId(categoryId);
    }

    /** Number of articles per category id (used on the categories page). */
    public Map<Long, Long> countArticlesByCategory() {
        Map<Long, Long> counts = new HashMap<>();
        for (Article article : articleRepository.findAll()) {
            Long categoryId = article.getCategoryId();
            if (categoryId != null) {
                counts.merge(categoryId, 1L, Long::sum);
            }
        }
        return counts;
    }

    /**
     * Creates a new article after validating the input.
     *
     * @param title      required, max 120 characters
     * @param content    required
     * @param categoryId required, must be an existing category
     * @return the saved article (with its generated id and timestamps)
     */
    public Article create(String title, String content, Long categoryId) {
        validate(title, content, categoryId);
        LocalDateTime now = LocalDateTime.now();
        Article article = new Article(null, title.trim(), content.trim(), categoryId, now, now);
        return articleRepository.save(article);
    }

    /**
     * Updates an existing article.
     *
     * @throws IllegalArgumentException when the article does not exist or
     *                                  the input is invalid
     */
    public Article update(Long id, String title, String content, Long categoryId) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Article not found: " + id));
        validate(title, content, categoryId);
        article.setTitle(title.trim());
        article.setContent(content.trim());
        article.setCategoryId(categoryId);
        article.setUpdatedAt(LocalDateTime.now());
        return articleRepository.save(article);
    }

    /** Deletes an article by id. */
    public void delete(Long id) {
        articleRepository.deleteById(id);
    }

    /**
     * Shared validation for create and update. Throws
     * IllegalArgumentException with a user-friendly message when invalid.
     */
    private void validate(String title, String content, Long categoryId) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title is required.");
        }
        if (title.trim().length() > 120) {
            throw new IllegalArgumentException("Title must be 120 characters or fewer.");
        }
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Content is required.");
        }
        if (categoryId == null || categoryRepository.findById(categoryId).isEmpty()) {
            throw new IllegalArgumentException("Please choose a valid category.");
        }
    }
}
