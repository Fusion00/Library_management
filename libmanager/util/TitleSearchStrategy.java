package com.airtribe.libmanager.util;

import com.airtribe.libmanager.entity.Book;
import com.airtribe.libmanager.interfaces.SearchStrategy;
import java.util.List;
import java.util.stream.Collectors;

public class TitleSearchStrategy implements SearchStrategy {
    @Override
    public List<Book> search(List<Book> inventory, String query) {
        return inventory.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
    }
}