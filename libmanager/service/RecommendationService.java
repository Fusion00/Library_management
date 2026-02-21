package com.airtribe.libmanager.service;

import com.airtribe.libmanager.entity.Book;
import com.airtribe.libmanager.entity.Patron;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RecommendationService {
    public List<Book> recommendBooks(Patron patron, List<Book> allBooks) {
        Set<String> readAuthors = patron.getBorrowingHistory().stream()
                .map(Book::getAuthor).collect(Collectors.toSet());
        Set<String> readBookIds = patron.getBorrowingHistory().stream()
                .map(Book::getId).collect(Collectors.toSet());

        return allBooks.stream()
                .filter(Book::isAvailable)
                .filter(b -> readAuthors.contains(b.getAuthor()))
                .filter(b -> !readBookIds.contains(b.getId()))
                .collect(Collectors.toList());
    }
}