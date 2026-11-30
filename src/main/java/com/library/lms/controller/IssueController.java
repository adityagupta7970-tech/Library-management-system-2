package com.library.lms.controller;

import com.library.lms.model.Book;
import com.library.lms.model.Issue;
import com.library.lms.service.BookService;
import com.library.lms.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/issues")
public class IssueController {

    @Autowired
    private IssueService issueService;

    @Autowired
    private BookService bookService;

    @GetMapping
    public String viewIssuesPage(Model model) {
        model.addAttribute("listIssues", issueService.getAllIssues());
        return "issues";
    }

    @GetMapping("/new")
    public String showNewIssueForm(Model model) {
        Issue issue = new Issue();
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("issue", issue);
        model.addAttribute("books", books);
        return "issue-book";
    }

    @PostMapping("/save")
    public String saveIssue(@ModelAttribute("issue") Issue issue, Model model) {
        try {
            issueService.issueBook(issue);
            return "redirect:/issues";
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("issue", issue);
            model.addAttribute("books", bookService.getAllBooks());
            return "issue-book";
        }
    }

    @PostMapping("/return/{id}")
    public String returnBook(@PathVariable(value = "id") Long id) {
        issueService.returnBook(id);
        return "redirect:/issues";
    }
}
