package com.airtribe.libmanager.service;

import com.airtribe.libmanager.entity.Patron;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class PatronService {
    private final Map<String, Patron> patrons = new HashMap<>();

    public void addPatron(Patron patron) { patrons.put(patron.getId(), patron); }
    public Optional<Patron> getPatron(String patronId) { return Optional.ofNullable(patrons.get(patronId)); }
}