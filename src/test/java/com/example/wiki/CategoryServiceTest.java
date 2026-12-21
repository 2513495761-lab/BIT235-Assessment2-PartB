package com.example.wiki;

import com.example.wiki.model.Category;
import com.example.wiki.repository.CategoryRepository;
import com.example.wiki.service.CategoryService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * Unit tests for CategoryService: creating a category, rejecting an empty name
 * and rejecting a duplicate name.
 */
class CategoryServiceTest {

    private final CategoryService categoryService = new CategoryService(new CategoryRepository());

    @Test
    void createSavesANewCategory() {
        Category created = categoryService.create("Programming", "Code notes");
        assertEquals("Programming", created.getName());
        assertEquals(1, categoryService.findAll().size());
    }

    @Test
    void createRejectsANameThatIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> categoryService.create("   ", ""));
    }

    @Test
    void createRejectsADuplicateName() {
        categoryService.create("Campus Life", "First one");
        assertThrows(IllegalArgumentException.class, () -> categoryService.create("campus life", "Second one"));
    }
}
