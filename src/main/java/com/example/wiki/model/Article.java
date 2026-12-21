package com.example.wiki.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * Article is a MODEL class. It represents one wiki article.
 *
 * Relationship: each Article belongs to ONE Category (categoryId) and
 * a Category can contain many Articles.
 *
 * The content is plain text. When it is displayed in Thymeleaf we always use
 * th:text (never th:utext) so any HTML typed by an admin is escaped and cannot
 * be executed in another user's browser (basic XSS protection).
 */
public class Article {

    /** Length of the preview shown on the home page and in article lists. */
    public static final int PREVIEW_LENGTH = 140;

    /** Display format for dates, e.g. "19 Dec 2026" (English month names on any computer). */
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH);

    private Long id;
    private String title;
    private String content;
    private Long categoryId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Article() {
    }

    public Article(Long id, String title, String content, Long categoryId,
                   LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.categoryId = categoryId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    /**
     * Returns the first PREVIEW_LENGTH (140) characters of the content,
     * with all line breaks collapsed into single spaces. If the article is
     * longer, an ellipsis is appended so the reader knows there is more.
     * Used by the home page and article lists ("Read more" link).
     */
    public String getPreview() {
        String plain = (content == null) ? "" : content.replaceAll("\\s+", " ").trim();
        if (plain.length() <= PREVIEW_LENGTH) {
            return plain;
        }
        return plain.substring(0, PREVIEW_LENGTH).trim() + "…";
    }

    /** Returns the creation date in a friendly format for the templates. */
    public String getFormattedCreatedAt() {
        return createdAt == null ? "" : DATE_FORMAT.format(createdAt);
    }
}
