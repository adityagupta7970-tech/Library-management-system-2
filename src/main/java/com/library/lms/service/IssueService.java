package com.library.lms.service;

import com.library.lms.model.Issue;
import java.util.List;

public interface IssueService {
    List<Issue> getAllIssues();
    Issue issueBook(Issue issue);
    Issue returnBook(Long id);
    long getIssuedBooksCount();
}
