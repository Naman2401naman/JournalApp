package com.example.journalApp.service;

import com.example.journalApp.dto.JournalEntryRequest;
import com.example.journalApp.entity.JournalEntry;
import com.example.journalApp.entity.User;
import com.example.journalApp.repository.JournalEntryRepository;
import com.example.journalApp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class JournalEntryService {

    private final JournalEntryRepository journalEntryRepository;
    private final UserRepository userRepository;

    public JournalEntryService(JournalEntryRepository journalEntryRepository, UserRepository userRepository) {
        this.journalEntryRepository = journalEntryRepository;
        this.userRepository = userRepository;
    }

    public List<JournalEntry> getEntriesForUser(String userName, String keyword, String sentiment, String category, Boolean favouriteOnly) {
        User user = getUser(userName);
        String normalizedKeyword = keyword == null ? null : keyword.trim().toLowerCase(Locale.ROOT);

        return user.getJournalEntries().stream()
                .filter(entry -> normalizedKeyword == null || normalizedKeyword.isEmpty()
                        || entry.getTitle().toLowerCase(Locale.ROOT).contains(normalizedKeyword)
                        || entry.getContent().toLowerCase(Locale.ROOT).contains(normalizedKeyword))
                .filter(entry -> sentiment == null || sentiment.isBlank()
                        || (entry.getSentiment() != null && entry.getSentiment().name().equalsIgnoreCase(sentiment)))
                .filter(entry -> category == null || category.isBlank()
                        || (entry.getCategory() != null && entry.getCategory().name().equalsIgnoreCase(category)))
                .filter(entry -> favouriteOnly == null || !favouriteOnly || entry.isFavourite())
                .sorted(Comparator.comparing(JournalEntry::getUpdatedAt, Comparator.nullsLast(Comparator.reverseOrder())))
                .collect(Collectors.toList());
    }

    public JournalEntry createEntry(String userName, JournalEntryRequest request) {
        User user = getUser(userName);
        JournalEntry entry = new JournalEntry();
        entry.setId(null);
        entry.setTitle(request.getTitle().trim());
        entry.setContent(request.getContent().trim());
        entry.setCategory(request.getCategory());
        entry.setSentiment(request.getSentiment());
        entry.setFavourite(request.isFavourite());
        entry.setCreatedAt(LocalDateTime.now());
        entry.setUpdatedAt(LocalDateTime.now());
        JournalEntry savedEntry = journalEntryRepository.save(entry);
        user.getJournalEntries().add(savedEntry);
        userRepository.save(user);
        return savedEntry;
    }

    public JournalEntry updateEntry(String userName, String entryId, JournalEntryRequest request) {
        User user = getUser(userName);
        JournalEntry existingEntry = user.getJournalEntries().stream()
                .filter(entry -> entryId.equals(entry.getId()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Journal entry not found: " + entryId));

        existingEntry.setTitle(request.getTitle().trim());
        existingEntry.setContent(request.getContent().trim());
        existingEntry.setSentiment(request.getSentiment());
        existingEntry.setCategory(request.getCategory());
        existingEntry.setFavourite(request.isFavourite());
        existingEntry.setUpdatedAt(LocalDateTime.now());
        return journalEntryRepository.save(existingEntry);
    }

    public void deleteEntry(String userName, String entryId) {
        User user = getUser(userName);
        boolean removed = user.getJournalEntries().removeIf(entry -> entryId.equals(entry.getId()));
        if (!removed) {
            throw new IllegalArgumentException("Journal entry not found: " + entryId);
        }
        userRepository.save(user);
        journalEntryRepository.deleteById(entryId);
    }

    private User getUser(String userName) {
        return userRepository.findByUserName(userName)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userName));
    }
}
