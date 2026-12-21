package com.example.wiki.repository;

import com.example.wiki.model.Article;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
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
 * ArticleRepository is the REPOSITORY layer for wiki articles.
 * Articles are kept in an in-memory HashMap. Each article stores the id of
 * its category (categoryId), which models the "one category, many articles"
 * relationship.
 */
@Repository
public class ArticleRepository {

    /** In-memory "article table": id -> Article. */
    private final Map<Long, Article> articles = new ConcurrentHashMap<>();

    /** Generates unique ids for new articles. */
    private final AtomicLong idSequence = new AtomicLong(0);

    /** Saves (inserts or updates) an article and returns it with its id. */
    public Article save(Article article) {
        if (article.getId() == null) {
            article.setId(idSequence.incrementAndGet());
        }
        articles.put(article.getId(), article);
        return article;
    }

    /** Finds an article by its id. */
    public Optional<Article> findById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(articles.get(id));
    }

    /** Returns all articles, newest first. */
    public List<Article> findAll() {
        List<Article> list = new ArrayList<>(articles.values());
        list.sort(Comparator.comparing(Article::getCreatedAt,
                Comparator.nullsLast(Comparator.reverseOrder())));
        return list;
    }

    /** Returns all articles that belong to the given category, newest first. */
    public List<Article> findByCategoryId(Long categoryId) {
        List<Article> list = new ArrayList<>();
        for (Article article : articles.values()) {
            if (categoryId != null && categoryId.equals(article.getCategoryId())) {
                list.add(article);
            }
        }
        list.sort(Comparator.comparing(Article::getCreatedAt,
                Comparator.nullsLast(Comparator.reverseOrder())));
        return list;
    }

    /** Deletes an article by id. */
    public void deleteById(Long id) {
        articles.remove(id);
    }

    /** True when no articles exist yet (used by the data seeder). */
    public boolean isEmpty() {
        return articles.isEmpty();
    }
}
