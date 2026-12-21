package com.example.wiki;

import com.example.wiki.model.Article;
import com.example.wiki.model.Category;
import com.example.wiki.repository.ArticleRepository;
import com.example.wiki.repository.CategoryRepository;
import com.example.wiki.service.ArticleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * Unit tests for ArticleService: creating, updating and deleting articles,
 * validation of empty input, and filtering by category.
 */
class ArticleServiceTest {

    private ArticleRepository articleRepository;
    private CategoryRepository categoryRepository;
    private ArticleService articleService;
    private Category programming;
    private Category campusLife;

    @BeforeEach
    void setUp() {
        articleRepository = new ArticleRepository();
        categoryRepository = new CategoryRepository();
        articleService = new ArticleService(articleRepository, categoryRepository);
        programming = categoryRepository.save(new Category(null, "Programming", "Code notes"));
        campusLife = categoryRepository.save(new Category(null, "Campus Life", "Life on campus"));
    }

    @Test
    void createAssignsAnIdAndTimestamps() {
        Article created = articleService.create("Hello World", "This is the first wiki article.", programming.getId());
        assertNotNull(created.getId());
        assertNotNull(created.getCreatedAt());
        assertNotNull(created.getUpdatedAt());
        assertEquals("Hello World", created.getTitle());
    }

    @Test
    void createRejectsABlankTitle() {
        assertThrows(IllegalArgumentException.class,
                () -> articleService.create("  ", "Some content here", programming.getId()));
    }

    @Test
    void createRejectsAnUnknownCategory() {
        assertThrows(IllegalArgumentException.class,
                () -> articleService.create("Title", "Some content here", 999L));
    }

    @Test
    void updateChangesTheFields() {
        Article created = articleService.create("Old title", "Old content text", programming.getId());
        Article updated = articleService.update(created.getId(), "New title", "New content text", campusLife.getId());
        assertEquals("New title", updated.getTitle());
        assertEquals("New content text", updated.getContent());
        assertEquals(campusLife.getId(), updated.getCategoryId());
    }

    @Test
    void deleteRemovesTheArticle() {
        Article created = articleService.create("Delete me", "Some content here", programming.getId());
        articleService.delete(created.getId());
        assertTrue(articleService.findById(created.getId()).isEmpty());
    }

    @Test
    void findByCategoryIdReturnsOnlyArticlesOfThatCategory() {
        articleService.create("A", "Content A here.", programming.getId());
        articleService.create("B", "Content B here.", campusLife.getId());
        List<Article> list = articleService.findByCategoryId(programming.getId());
        assertEquals(1, list.size());
        assertEquals("A", list.get(0).getTitle());
    }

    @Test
    void previewIsLimitedTo140CharactersAndEndsWithEllipsis() {
        StringBuilder longText = new StringBuilder();
        for (int i = 0; i < 60; i++) {
            longText.append("word ");
        }
        Article article = new Article(null, "Long", longText.toString(), programming.getId(), null, null);
        String preview = article.getPreview();
        assertTrue(preview.length() <= Article.PREVIEW_LENGTH + 1);
        assertTrue(preview.endsWith("…"));
        assertFalse(preview.length() > 150);
    }
}
