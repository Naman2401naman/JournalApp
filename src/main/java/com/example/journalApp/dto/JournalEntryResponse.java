package com.example.journalApp.dto;

import com.example.journalApp.entity.JournalEntry;

import java.time.LocalDateTime;

public class JournalEntryResponse {

    private final String id;
    private final String title;
    private final String content;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
    private final String sentiment;
    private final String category;
    private final boolean favourite;

    public JournalEntryResponse(
            String id,
            String title,
            String content,
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            String sentiment,
            String category,
            boolean favourite
    ) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.sentiment = sentiment;
        this.category = category;
        this.favourite = favourite;
    }

    public static JournalEntryResponse from(JournalEntry entry) {
        return new JournalEntryResponse(
                entry.getId(),
                entry.getTitle(),
                entry.getContent(),
                entry.getCreatedAt(),
                entry.getUpdatedAt(),
                entry.getSentiment() == null ? null : entry.getSentiment().name(),
                entry.getCategory() == null ? null : entry.getCategory().name(),
                entry.isFavourite()
        );
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public String getSentiment() {
        return sentiment;
    }

    public String getCategory() {
        return category;
    }

    public boolean isFavourite() {
        return favourite;
    }
}
