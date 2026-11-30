package com.library.lms.service;

import com.library.lms.model.Book;
import java.util.List;

public interface BookService {
    List<Book> getAllBooks();
    Book saveBook(Book book);
    Book getBookById(Long id);
    Book updateBook(Book book);
    void deleteBookById(Long id);
    long getTotalBooksCount();
    long getAvailableBooksCount();
}
