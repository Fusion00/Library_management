package com.airtribe.libmanager.service;

import com.airtribe.libmanager.entity.Book;
import com.airtribe.libmanager.exception.BookNotAvailableException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BranchTransferService {
    private static final Logger log = LoggerFactory.getLogger(BranchTransferService.class);

    public void transferBook(Book book, String targetBranchId) {
        if (!book.isAvailable()) {
            throw new BookNotAvailableException("Cannot transfer book " + book.getTitle() + ". It is currently checked out.");
        }
        String oldBranch = book.getCurrentBranchId();
        book.setCurrentBranchId(targetBranchId);
        log.info("Transferred '{}' from Branch {} to Branch {}", book.getTitle(), oldBranch, targetBranchId);
    }
}