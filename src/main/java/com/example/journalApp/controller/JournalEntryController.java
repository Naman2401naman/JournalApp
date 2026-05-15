package com.example.journalApp.controller;

import com.example.journalApp.dto.JournalEntryRequest;
import com.example.journalApp.dto.JournalEntryResponse;
import com.example.journalApp.entity.JournalEntry;
import com.example.journalApp.service.JournalEntryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/journal")
public class JournalEntryController {

    private final JournalEntryService journalEntryService;

    public JournalEntryController(JournalEntryService journalEntryService) {
        this.journalEntryService = journalEntryService;
    }

    @GetMapping
    public List<JournalEntryResponse> getEntries(
            @RequestParam String userName,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String sentiment,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Boolean favouriteOnly
    ) {
        return journalEntryService.getEntriesForUser(userName, keyword, sentiment, category, favouriteOnly)
                .stream()
                .map(JournalEntryResponse::from)
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<JournalEntryResponse> createEntry(
            @RequestParam String userName,
            @Validated @RequestBody JournalEntryRequest entry
    ) {
        JournalEntry saved = journalEntryService.createEntry(userName, entry);
        return ResponseEntity.status(HttpStatus.CREATED).body(JournalEntryResponse.from(saved));
    }

    @PutMapping("/{entryId}")
    public JournalEntryResponse updateEntry(
            @PathVariable String entryId,
            @RequestParam String userName,
            @Validated @RequestBody JournalEntryRequest entry
    ) {
        return JournalEntryResponse.from(journalEntryService.updateEntry(userName, entryId, entry));
    }

    @DeleteMapping("/{entryId}")
    public ResponseEntity<Void> deleteEntry(@PathVariable String entryId, @RequestParam String userName) {
        journalEntryService.deleteEntry(userName, entryId);
        return ResponseEntity.noContent().build();
    }
}
