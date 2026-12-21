package com.example.wiki.service;

import com.example.wiki.model.Category;
import com.example.wiki.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * CategoryService is the SERVICE layer for categories. It validates the input
 * (a category must have a name, and names must be unique) and talks to the
 * CategoryRepository.
 */
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    /** All categories, ordered by name. */
    public List<Category> findAll() {
        List<Category> list = categoryRepository.findAll();
        list.sort(Comparator.comparing(Category::getName, String.CASE_INSENSITIVE_ORDER));
        return list;
    }

    /** Finds one category by id. */
    public Optional<Category> findById(Long id) {
        return categoryRepository.findById(id);
    }

    /**
     * Creates a new category after validating the input.
     *
     * @param name        category name (required, unique, max 60 characters)
     * @param description short description (optional, max 255 characters)
     * @return the saved category (with its generated id)
     */
    public Category create(String name, String description) {
        checkName(name);
        checkDescription(description);

        String cleanName = name.trim();
        boolean duplicate = categoryRepository.findAll().stream()
                .anyMatch(c -> c.getName().equalsIgnoreCase(cleanName));
        if (duplicate) {
            throw new IllegalArgumentException("A category with that name already exists.");
        }

        String cleanDescription = (description == null) ? "" : description.trim();
        return categoryRepository.save(new Category(null, cleanName, cleanDescription));
    }

    /** Validates a category name (used by create). */
    private void checkName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Category name is required.");
        }
        if (name.trim().length() > 60) {
            throw new IllegalArgumentException("Category name must be 60 characters or fewer.");
        }
    }

    /** Validates the optional description. */
    private void checkDescription(String description) {
        if (description != null && description.trim().length() > 255) {
            throw new IllegalArgumentException("Description must be 255 characters or fewer.");
        }
    }
}
