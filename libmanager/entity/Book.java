package com.airtribe.libmanager.entity;

public class Book {
    private String id;
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private boolean isAvailable;
    private String currentBranchId;

    public Book(String id, String title, String author, String isbn, int publicationYear, String currentBranchId) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.isAvailable = true;
        this.currentBranchId = currentBranchId;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    public String getCurrentBranchId() { return currentBranchId; }
    public void setCurrentBranchId(String currentBranchId) { this.currentBranchId = currentBranchId; }

    @Override
    public String toString() {
        return "Book{title='" + title + "', author='" + author + "'}";
    }
}