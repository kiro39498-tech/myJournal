package com.benzenebyte.journalApp.controller;

import com.benzenebyte.journalApp.entity.JournalEntry;
import com.benzenebyte.journalApp.repository.JournalEntryRepository;
import com.benzenebyte.journalApp.service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerv2 {

    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping
    public List<JournalEntry> getAll() {
        return journalEntryService.getAll();
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry) {
        myEntry.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(myEntry);
        return true;
    }

    @GetMapping("/id/{myId}")
    public Optional<JournalEntry> getJournalEntryById(@PathVariable ObjectId myId) {
        return journalEntryService.getById(myId);
    }

    @DeleteMapping("/id/{myId}")
    public boolean deleteEntryById(@PathVariable ObjectId myId) {
        journalEntryService.deleteEntry(myId);
        return true;
    }

    @PutMapping("/id/{myId}")
    public boolean updateJournalById(@PathVariable ObjectId myId, @RequestBody JournalEntry myEntry) {
        JournalEntry old = journalEntryService.getById(myId).orElse(null);
        if(old != null) {
            old.setTitle(myEntry.getTitle() != null && !myEntry.getTitle().equals("") ? myEntry.getTitle() : old.getTitle());
            old.setContent(myEntry.getContent() != null && !myEntry.getContent().equals("") ? myEntry.getTitle() : old.getTitle());
        }

        journalEntryService.saveEntry(old);
        return true;
    }
}