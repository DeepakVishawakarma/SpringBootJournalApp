package com.learningwithdeepak.journalApp.controller;

import com.learningwithdeepak.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {
    private final Map<Long, JournalEntry> journalEntries= new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAll(){
        return new ArrayList<>(journalEntries.values());
    }

    @GetMapping("{myId}")
    public JournalEntry getJournalById(@PathVariable long myId){
        return journalEntries.get(myId);
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry journalEntry){
        journalEntries.put(journalEntry.getId(),journalEntry);
        return true;
    }

    @PutMapping("{id}")
    public JournalEntry updateEntry(@PathVariable long id, @RequestBody JournalEntry journalEntry){
        journalEntries.put(id,journalEntry);
        return journalEntries.get(id);
    }

    @DeleteMapping("{myId}")
    public JournalEntry removeJournalById(@PathVariable long myId){
        return journalEntries.remove(myId);
    }
}
