/*
    Name: Lu Chen Jingqi
    Student ID: S1580905
    BIT235 Assessment 2 - Part B: Wiki Application Project

    app.js - client-side (JavaScript) validation and confirmation dialogs.
    The HTML forms already use HTML5 validation (required, minlength...).
    This script adds a second layer BEFORE the form is sent to the server:
      - article form : title length, content length, category chosen,
                       and a "Save this article?" confirm
      - delete form  : "Delete this article permanently?" confirm
      - category form: name length and a "Create this category?" confirm
      - login form   : non-empty username / password
*/

document.addEventListener("DOMContentLoaded", function () {

    /* ---------- article create / edit form ---------- */
    var articleForm = document.getElementById("articleForm");
    if (articleForm) {
        articleForm.addEventListener("submit", function (event) {
            var title = document.getElementById("title").value.trim();
            var content = document.getElementById("content").value.trim();
            var categoryId = document.getElementById("categoryId").value;

            if (title.length < 3) {
                alert("Title must be at least 3 characters long.");
                event.preventDefault();
                return;
            }
            if (title.length > 120) {
                alert("Title must be 120 characters or fewer.");
                event.preventDefault();
                return;
            }
            if (!categoryId) {
                alert("Please choose a category.");
                event.preventDefault();
                return;
            }
            if (content.length < 10) {
                alert("Content must be at least 10 characters long.");
                event.preventDefault();
                return;
            }
            if (!confirm("Save this article?")) {
                event.preventDefault();
            }
        });
    }

    /* ---------- delete confirmation form ---------- */
    var deleteForm = document.getElementById("deleteForm");
    if (deleteForm) {
        deleteForm.addEventListener("submit", function (event) {
            if (!confirm("Delete this article permanently? This cannot be undone.")) {
                event.preventDefault();
            }
        });
    }

    /* ---------- create category form ---------- */
    var categoryForm = document.getElementById("categoryForm");
    if (categoryForm) {
        categoryForm.addEventListener("submit", function (event) {
            var name = document.getElementById("name").value.trim();
            if (name.length < 2) {
                alert("Category name must be at least 2 characters long.");
                event.preventDefault();
                return;
            }
            if (!confirm("Create this category?")) {
                event.preventDefault();
            }
        });
    }

    /* ---------- login form ---------- */
    var loginForm = document.getElementById("loginForm");
    if (loginForm) {
        loginForm.addEventListener("submit", function (event) {
            var username = document.getElementById("username").value.trim();
            var password = document.getElementById("password").value;
            if (username === "" || password === "") {
                alert("Please enter both a username and a password.");
                event.preventDefault();
            }
        });
    }
});
