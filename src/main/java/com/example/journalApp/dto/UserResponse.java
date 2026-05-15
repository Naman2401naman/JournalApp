package com.example.journalApp.dto;

import com.example.journalApp.entity.User;

import java.util.List;

public class UserResponse {

    private final String id;
    private final String userName;
    private final String email;
    private final boolean sentimentAnalysis;
    private final List<String> roles;
    private final int journalEntryCount;
    private final String createdAt;

    public UserResponse(
            String id,
            String userName,
            String email,
            boolean sentimentAnalysis,
            List<String> roles,
            int journalEntryCount,
            String createdAt
    ) {
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.sentimentAnalysis = sentimentAnalysis;
        this.roles = roles;
        this.journalEntryCount = journalEntryCount;
        this.createdAt = createdAt;
    }

    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getUserName(),
                user.getEmail(),
                user.isSentimentAnalysis(),
                user.getRoles(),
                user.getJournalEntries() == null ? 0 : user.getJournalEntries().size(),
                user.getCreatedAt() == null ? null : user.getCreatedAt().toString()
        );
    }

    public String getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public String getEmail() {
        return email;
    }

    public boolean isSentimentAnalysis() {
        return sentimentAnalysis;
    }

    public List<String> getRoles() {
        return roles;
    }

    public int getJournalEntryCount() {
        return journalEntryCount;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
