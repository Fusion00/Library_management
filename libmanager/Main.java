package com.airtribe.libmanager;

import com.airtribe.libmanager.Constants.AppConstants;
import com.airtribe.libmanager.entity.Book;
import com.airtribe.libmanager.entity.Patron;
import com.airtribe.libmanager.exception.BookNotAvailableException;
import com.airtribe.libmanager.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    CommandLineRunner runDemo(BookService bookService, PatronService patronService,
                              LendingService lendingService, ReservationService reservationService,
                              BranchTransferService branchTransferService, RecommendationService recommendationService) {
        return args -> {
            log.info("--- STARTING LIBMANAGER MANUAL TEST RUNNER ---");

            Book b1 = new Book("1", "The Hobbit", "J.R.R. Tolkien", "ISBN-001", 1937, "BRANCH-A");
            Book b2 = new Book("2", "The Fellowship of the Ring", "J.R.R. Tolkien", "ISBN-002", 1954, "BRANCH-A");
            bookService.addBook(b1);
            bookService.addBook(b2);

            Patron p1 = new Patron("P1", "Alice", "user@test.com");
            Patron p2 = new Patron("P2", "Bob", "test@test.com");
            patronService.addPatron(p1);
            patronService.addPatron(p2);

            log.info("Search Result: {}", bookService.searchBooks(AppConstants.SEARCH_TYPE_AUTHOR, "Tolkien"));

            try {
                lendingService.checkoutBook(b1, p1);
                lendingService.checkoutBook(b1, p2);
            } catch (BookNotAvailableException e) {
                log.warn(e.getMessage());
                reservationService.reserveBook(b1, p2);
            }

            lendingService.returnBook(b1);
            branchTransferService.transferBook(b2, "BRANCH-B");

            log.info("Recommendations for Alice: {}", recommendationService.recommendBooks(p1, bookService.getAllBooks()));
        };
    }
}