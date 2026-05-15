package com.example.journalApp.dto;

import java.util.Map;

public class DashboardSummaryResponse {

    private final long totalUsers;
    private final long totalEntries;
    private final long todayEntries;
    private final String mostActiveUser;
    private final Map<String, Long> categoryBreakdown;
    private final Map<String, Long> sentimentBreakdown;

    public DashboardSummaryResponse(
            long totalUsers,
            long totalEntries,
            long todayEntries,
            String mostActiveUser,
            Map<String, Long> categoryBreakdown,
            Map<String, Long> sentimentBreakdown
    ) {
        this.totalUsers = totalUsers;
        this.totalEntries = totalEntries;
        this.todayEntries = todayEntries;
        this.mostActiveUser = mostActiveUser;
        this.categoryBreakdown = categoryBreakdown;
        this.sentimentBreakdown = sentimentBreakdown;
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public long getTotalEntries() {
        return totalEntries;
    }

    public long getTodayEntries() {
        return todayEntries;
    }

    public String getMostActiveUser() {
        return mostActiveUser;
    }

    public Map<String, Long> getCategoryBreakdown() {
        return categoryBreakdown;
    }

    public Map<String, Long> getSentimentBreakdown() {
        return sentimentBreakdown;
    }
}
