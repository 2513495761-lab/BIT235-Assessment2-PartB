package com.example.wiki.controller;

import com.example.wiki.model.Article;
import com.example.wiki.model.Category;
import com.example.wiki.service.ArticleService;
import com.example.wiki.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Name: Lu Chen Jingqi
 * Student ID: S1580905
 * BIT235 Assessment 2 - Part B: Wiki Application Project
 *
 * AdminController is the ADMIN-ONLY area. Every URL under /admin is protected
 * by LoginInterceptor, which checks the session and redirects visitors who
 * are not logged in to /login.
 *
 * It implements the CRUD workflow for articles (create, read, update, delete)
 * and the create workflow for categories:
 *
 *   GET  /admin                      -> admin console (all articles)
 *   GET  /admin/articles/new         -> form: create an article
 *   POST /admin/articles/new         -> save the new article
 *   GET  /admin/articles/{id}/edit   -> form: edit an article
 *   POST /admin/articles/{id}/edit   -> save the changes
 *   GET  /admin/articles/{id}/delete -> delete confirmation page
 *   POST /admin/articles/{id}/delete -> really delete the article
 *   GET  /admin/categories/new       -> form: create a category
 *   POST /admin/categories/new       -> save the new category
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ArticleService articleService;
    private final CategoryService categoryService;

    public AdminController(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    /** Admin console: a table of all articles with Edit and Delete links. */
    @GetMapping
    public String showAdminConsole(Model model) {
        model.addAttribute("articles", articleService.findAll());
        model.addAttribute("categories", categoryService.findAll());

        // id -> Category so the table can show each article's category name.
        Map<Long, Category> categoryMap = new HashMap<>();
        for (Category category : categoryService.findAll()) {
            categoryMap.put(category.getId(), category);
        }
        model.addAttribute("categoryMap", categoryMap);
        return "admin";
    }

    // ------------------------------------------------------------------
    // CREATE an article
    // ------------------------------------------------------------------

    /** Shows the empty "create article" form. */
    @GetMapping("/articles/new")
    public String showCreateArticleForm(Model model) {
        model.addAttribute("mode", "create");
        model.addAttribute("formAction", "/admin/articles/new");
        model.addAttribute("categories", categoryService.findAll());
        return "article-form";
    }

    /** Saves the new article, or shows the form again with an error message. */
    @PostMapping("/articles/new")
    public String createArticle(@RequestParam(name = "title", required = false) String title,
                                @RequestParam(name = "content", required = false) String content,
                                @RequestParam(name = "categoryId", required = false) Long categoryId,
                                Model model, RedirectAttributes redirectAttributes) {
        try {
            Article created = articleService.create(title, content, categoryId);
            redirectAttributes.addFlashAttribute("message",
                    "Article \"" + created.getTitle() + "\" was created successfully.");
            return "redirect:/admin";
        } catch (IllegalArgumentException ex) {
            // Validation failed: rebuild the form with the values the user typed.
            model.addAttribute("mode", "create");
            model.addAttribute("formAction", "/admin/articles/new");
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("title", title);
            model.addAttribute("content", content);
            model.addAttribute("selectedCategoryId", categoryId);
            model.addAttribute("categories", categoryService.findAll());
            return "article-form";
        }
    }

    // ------------------------------------------------------------------
    // UPDATE an article
    // ------------------------------------------------------------------

    /** Shows the "edit article" form filled with the current values. */
    @GetMapping("/articles/{id}/edit")
    public String showEditArticleForm(@PathVariable Long id, Model model) {
        Optional<Article> articleOpt = articleService.findById(id);
        if (articleOpt.isEmpty()) {
            return "redirect:/admin";
        }
        Article article = articleOpt.get();
        model.addAttribute("mode", "edit");
        model.addAttribute("formAction", "/admin/articles/" + article.getId() + "/edit");
        model.addAttribute("articleId", article.getId());
        model.addAttribute("title", article.getTitle());
        model.addAttribute("content", article.getContent());
        model.addAttribute("selectedCategoryId", article.getCategoryId());
        model.addAttribute("categories", categoryService.findAll());
        return "article-form";
    }

    /** Saves the changes, or shows the form again with an error message. */
    @PostMapping("/articles/{id}/edit")
    public String updateArticle(@PathVariable Long id,
                                @RequestParam(name = "title", required = false) String title,
                                @RequestParam(name = "content", required = false) String content,
                                @RequestParam(name = "categoryId", required = false) Long categoryId,
                                Model model, RedirectAttributes redirectAttributes) {
        try {
            Article updated = articleService.update(id, title, content, categoryId);
            redirectAttributes.addFlashAttribute("message",
                    "Article \"" + updated.getTitle() + "\" was updated successfully.");
            return "redirect:/admin";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("mode", "edit");
            model.addAttribute("formAction", "/admin/articles/" + id + "/edit");
            model.addAttribute("articleId", id);
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("title", title);
            model.addAttribute("content", content);
            model.addAttribute("selectedCategoryId", categoryId);
            model.addAttribute("categories", categoryService.findAll());
            return "article-form";
        }
    }

    // ------------------------------------------------------------------
    // DELETE an article (two steps: confirmation page, then POST)
    // ------------------------------------------------------------------

    /** Delete confirmation page: shows the article and asks "are you sure?". */
    @GetMapping("/articles/{id}/delete")
    public String showDeleteConfirmation(@PathVariable Long id, Model model) {
        Optional<Article> articleOpt = articleService.findById(id);
        if (articleOpt.isEmpty()) {
            return "redirect:/admin";
        }
        Article article = articleOpt.get();
        model.addAttribute("article", article);
        model.addAttribute("category",
                categoryService.findById(article.getCategoryId()).orElse(null));
        return "article-delete";
    }

    /** Really deletes the article after the admin confirmed. */
    @PostMapping("/articles/{id}/delete")
    public String deleteArticle(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Optional<Article> articleOpt = articleService.findById(id);
        if (articleOpt.isPresent()) {
            String title = articleOpt.get().getTitle();
            articleService.delete(id);
            redirectAttributes.addFlashAttribute("message",
                    "Article \"" + title + "\" was deleted.");
        }
        return "redirect:/admin";
    }

    // ------------------------------------------------------------------
    // CREATE a category
    // ------------------------------------------------------------------

    /** Shows the "create category" form. */
    @GetMapping("/categories/new")
    public String showCreateCategoryForm() {
        return "category-form";
    }

    /** Saves the new category, or shows the form again with an error message. */
    @PostMapping("/categories/new")
    public String createCategory(@RequestParam(name = "name", required = false) String name,
                                 @RequestParam(name = "description", required = false) String description,
                                 Model model, RedirectAttributes redirectAttributes) {
        try {
            Category created = categoryService.create(name, description);
            redirectAttributes.addFlashAttribute("message",
                    "Category \"" + created.getName() + "\" was created successfully.");
            return "redirect:/admin";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("name", name);
            model.addAttribute("description", description);
            return "category-form";
        }
    }
}
