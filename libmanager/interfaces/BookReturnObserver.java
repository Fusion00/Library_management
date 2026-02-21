package com.airtribe.libmanager.interfaces;

import com.airtribe.libmanager.entity.Book;

public interface BookReturnObserver {
    void onBookReturned(Book book);
}