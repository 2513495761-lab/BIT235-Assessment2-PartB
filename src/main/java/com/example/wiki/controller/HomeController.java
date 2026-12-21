package com.example.wiki.controller;

import com.example.wiki.model.Article;
import com.example.wiki.model.Category;
import com.example.wiki.service.ArticleService;
import com.example.wiki.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * HomeController serves the PUBLIC pages of the wiki:
 *   GET /                 -> home page with previews of recent articles
 *   GET /articles         -> list of all articles
 *   GET /articles/{id}    -> a single article
 *   GET /categories       -> list of all categories
 *   GET /categories/{id}  -> a single category and its articles
 * No login is required for these pages.
 */
@Controller
public class HomeController {

    private final ArticleService articleService;
    private final CategoryService categoryService;

    public HomeController(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    /** Home page: the four most recent articles, each with a short preview. */
    @GetMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("recentArticles", articleService.findRecent(4));
        model.addAttribute("categoryMap", categoryMap());
        return "home";
    }

    /** All articles. */
    @GetMapping("/articles")
    public String showArticles(Model model) {
        model.addAttribute("articles", articleService.findAll());
        model.addAttribute("categoryMap", categoryMap());
        return "articles";
    }

    /** A single article, with a link to its category. */
    @GetMapping("/articles/{id}")
    public String showArticle(@PathVariable Long id, Model model) {
        Optional<Article> articleOpt = articleService.findById(id);
        if (articleOpt.isEmpty()) {
            // Unknown id: go back to the list instead of showing an error.
            return "redirect:/articles";
        }
        Article article = articleOpt.get();
        model.addAttribute("article", article);
        model.addAttribute("category",
                categoryService.findById(article.getCategoryId()).orElse(null));
        return "article";
    }

    /** All categories, with the number of articles in each. */
    @GetMapping("/categories")
    public String showCategories(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("counts", articleService.countArticlesByCategory());
        return "categories";
    }

    /** One category and the articles that belong to it. */
    @GetMapping("/categories/{id}")
    public String showCategory(@PathVariable Long id, Model model) {
        Optional<Category> categoryOpt = categoryService.findById(id);
        if (categoryOpt.isEmpty()) {
            return "redirect:/categories";
        }
        model.addAttribute("category", categoryOpt.get());
        model.addAttribute("articles", articleService.findByCategoryId(id));
        return "category";
    }

    /** Builds a map id -> Category so a template can show a category name from an article id. */
    private Map<Long, Category> categoryMap() {
        Map<Long, Category> map = new HashMap<>();
        for (Category category : categoryService.findAll()) {
            map.put(category.getId(), category);
        }
        return map;
    }
}
