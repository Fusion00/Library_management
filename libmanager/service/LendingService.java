package com.airtribe.libmanager.service;

import com.airtribe.libmanager.entity.Book;
import com.airtribe.libmanager.entity.Patron;
import com.airtribe.libmanager.exception.BookNotAvailableException;
import com.airtribe.libmanager.interfaces.BookReturnObserver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class LendingService {
    private static final Logger log = LoggerFactory.getLogger(LendingService.class);
    private final Map<String, String> borrowedBooks = new HashMap<>();
    private final List<BookReturnObserver> observers = new ArrayList<>();

    public void addObserver(BookReturnObserver observer) { this.observers.add(observer); }

    public void checkoutBook(Book book, Patron patron) {
        if (!book.isAvailable()) {
            throw new BookNotAvailableException("Book '" + book.getTitle() + "' is currently not available.");
        }
        book.setAvailable(false);
        borrowedBooks.put(book.getId(), patron.getId());
        patron.addToHistory(book);
        log.info("Book '{}' checked out by {}", book.getTitle(), patron.getName());
    }

    public void returnBook(Book book) {
        if (borrowedBooks.containsKey(book.getId())) {
            book.setAvailable(true);
            borrowedBooks.remove(book.getId());
            log.info("Book '{}' has been returned.", book.getTitle());
            observers.forEach(obs -> obs.onBookReturned(book));
        }
    }
}