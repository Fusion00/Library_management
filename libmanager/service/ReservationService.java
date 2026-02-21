package com.airtribe.libmanager.service;

import com.airtribe.libmanager.entity.Book;
import com.airtribe.libmanager.entity.Patron;
import com.airtribe.libmanager.interfaces.BookReturnObserver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

@Service
public class ReservationService implements BookReturnObserver {
    private static final Logger log = LoggerFactory.getLogger(ReservationService.class);
    private final Map<String, Queue<Patron>> reservations = new HashMap<>();

    public ReservationService(LendingService lendingService) {
        lendingService.addObserver(this);
    }

    public void reserveBook(Book book, Patron patron) {
        reservations.computeIfAbsent(book.getId(), k -> new LinkedList<>()).add(patron);
        log.info("Patron {} reserved book {}", patron.getName(), book.getTitle());
    }

    @Override
    public void onBookReturned(Book book) {
        Queue<Patron> waitingList = reservations.get(book.getId());
        if (waitingList != null && !waitingList.isEmpty()) {
            Patron nextPatron = waitingList.poll();
            log.info("NOTIFICATION: Dear {}, the book '{}' you reserved is now available!",
                    nextPatron.getName(), book.getTitle());
        }
    }
}