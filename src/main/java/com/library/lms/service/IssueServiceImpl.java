package com.library.lms.service;

import com.library.lms.model.Book;
import com.library.lms.model.Issue;
import com.library.lms.repository.BookRepository;
import com.library.lms.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class IssueServiceImpl implements IssueService {

    @Autowired
    private IssueRepository issueRepository;

    @Autowired
    private BookRepository bookRepository;

    @Override
    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    @Override
    public Issue issueBook(Issue issue) {
        Book book = bookRepository.findById(issue.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + issue.getBookId()));

        if (book.getAvailableQuantity() <= 0) {
            throw new RuntimeException("Book is not available for issue.");
        }

        book.setAvailableQuantity(book.getAvailableQuantity() - 1);
        bookRepository.save(book);

        issue.setIssueDate(LocalDate.now());
        issue.setStatus("Issued");
        
        return issueRepository.save(issue);
    }

    @Override
    public Issue returnBook(Long id) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Issue record not found with id: " + id));

        if ("Returned".equals(issue.getStatus())) {
            throw new RuntimeException("Book is already returned.");
        }

        Book book = bookRepository.findById(issue.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + issue.getBookId()));

        book.setAvailableQuantity(book.getAvailableQuantity() + 1);
        bookRepository.save(book);

        issue.setReturnDate(LocalDate.now());
        issue.setStatus("Returned");

        return issueRepository.save(issue);
    }

    @Override
    public long getIssuedBooksCount() {
        return issueRepository.findByStatus("Issued").size();
    }
}
