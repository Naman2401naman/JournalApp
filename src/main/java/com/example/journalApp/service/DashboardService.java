package com.example.journalApp.service;

import com.example.journalApp.dto.DashboardSummaryResponse;
import com.example.journalApp.entity.JournalEntry;
import com.example.journalApp.entity.User;
import com.example.journalApp.repository.JournalEntryRepository;
import com.example.journalApp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final UserRepository userRepository;
    private final JournalEntryRepository journalEntryRepository;

    public DashboardService(UserRepository userRepository, JournalEntryRepository journalEntryRepository) {
        this.userRepository = userRepository;
        this.journalEntryRepository = journalEntryRepository;
    }

    public DashboardSummaryResponse getSummary() {
        List<User> users = userRepository.findAll();
        List<JournalEntry> entries = journalEntryRepository.findAll();

        long todayEntries = entries.stream()
                .filter(entry -> entry.getCreatedAt() != null && LocalDate.now().equals(entry.getCreatedAt().toLocalDate()))
                .count();

        String mostActiveUser = users.stream()
                .max(Comparator.comparingInt(user -> user.getJournalEntries() == null ? 0 : user.getJournalEntries().size()))
                .map(User::getUserName)
                .orElse("N/A");

        Map<String, Long> categoryBreakdown = entries.stream()
                .filter(entry -> entry.getCategory() != null)
                .collect(Collectors.groupingBy(entry -> entry.getCategory().name(), LinkedHashMap::new, Collectors.counting()));

        Map<String, Long> sentimentBreakdown = entries.stream()
                .filter(entry -> entry.getSentiment() != null)
                .collect(Collectors.groupingBy(entry -> entry.getSentiment().name(), LinkedHashMap::new, Collectors.counting()));

        return new DashboardSummaryResponse(
                users.size(),
                entries.size(),
                todayEntries,
                mostActiveUser,
                categoryBreakdown,
                sentimentBreakdown
        );
    }
}
