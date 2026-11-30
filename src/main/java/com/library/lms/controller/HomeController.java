package com.library.lms.controller;

import com.library.lms.service.BookService;
import com.library.lms.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private BookService bookService;

    @Autowired
    private IssueService issueService;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("totalBooks", bookService.getTotalBooksCount());
        model.addAttribute("availableBooks", bookService.getAvailableBooksCount());
        model.addAttribute("issuedBooks", issueService.getIssuedBooksCount());
        return "index";
    }
}
