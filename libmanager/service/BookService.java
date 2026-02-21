package com.airtribe.libmanager.service;

import com.airtribe.libmanager.entity.Book;
import com.airtribe.libmanager.exception.BookNotFoundException;
import com.airtribe.libmanager.util.SearchStrategyFactory;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    private final List<Book> inventory = new ArrayList<>();

    public void addBook(Book book) { inventory.add(book); }
    public List<Book> getAllBooks() { return inventory; }

    public Book getBookById(String id) {
        return inventory.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException("Book with ID " + id + " not found."));
    }

    public List<Book> searchBooks(String type, String query) {
        return SearchStrategyFactory.getStrategy(type).search(inventory, query);
    }
}