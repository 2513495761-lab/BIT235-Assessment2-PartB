package com.example.wiki.repository;

import com.example.wiki.model.Category;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * CategoryRepository is the REPOSITORY layer for wiki categories.
 * Data is stored in an in-memory HashMap (no database is required for Part B).
 */
@Repository
public class CategoryRepository {

    /** In-memory "category table": id -> Category. */
    private final Map<Long, Category> categories = new ConcurrentHashMap<>();

    /** Generates unique ids for new categories. */
    private final AtomicLong idSequence = new AtomicLong(0);

    /** Saves (inserts or updates) a category and returns it with its id. */
    public Category save(Category category) {
        if (category.getId() == null) {
            category.setId(idSequence.incrementAndGet());
        }
        categories.put(category.getId(), category);
        return category;
    }

    /** Finds a category by its id. */
    public Optional<Category> findById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(categories.get(id));
    }

    /** Returns every category. */
    public List<Category> findAll() {
        return new ArrayList<>(categories.values());
    }

    /** Deletes a category by id. */
    public void deleteById(Long id) {
        categories.remove(id);
    }

    /** True when no categories exist yet (used by the data seeder). */
    public boolean isEmpty() {
        return categories.isEmpty();
    }
}
