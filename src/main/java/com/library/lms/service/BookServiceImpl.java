package com.library.lms.service;

import com.library.lms.model.Book;
import com.library.lms.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book saveBook(Book book) {
        if(book.getAvailableQuantity() == 0 && book.getId() == null && book.getQuantity() > 0) {
            book.setAvailableQuantity(book.getQuantity());
        }
        return bookRepository.save(book);
    }

    @Override
    public Book getBookById(Long id) {
        Optional<Book> optional = bookRepository.findById(id);
        Book book = null;
        if(optional.isPresent()) {
            book = optional.get();
        } else {
            throw new RuntimeException("Book not found for id :: " + id);
        }
        return book;
    }

    @Override
    public Book updateBook(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public void deleteBookById(Long id) {
        this.bookRepository.deleteById(id);
    }

    @Override
    public long getTotalBooksCount() {
        return bookRepository.findAll().stream().mapToLong(Book::getQuantity).sum();
    }

    @Override
    public long getAvailableBooksCount() {
        return bookRepository.findAll().stream().mapToLong(Book::getAvailableQuantity).sum();
    }
}
