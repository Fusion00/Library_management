package com.airtribe.libmanager.entity;

import java.util.ArrayList;
import java.util.List;

public class Patron {
    private String id;
    private String name;
    private String email;
    private List<Book> borrowingHistory;

    public Patron(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.borrowingHistory = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<Book> getBorrowingHistory() { return borrowingHistory; }
    public void addToHistory(Book book) { this.borrowingHistory.add(book); }
}