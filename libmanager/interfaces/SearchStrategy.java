package com.airtribe.libmanager.interfaces;

import com.airtribe.libmanager.entity.Book;
import java.util.List;

public interface SearchStrategy {
    List<Book> search(List<Book> inventory, String query);
}