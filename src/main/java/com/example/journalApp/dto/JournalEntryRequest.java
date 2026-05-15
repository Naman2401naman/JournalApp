package com.example.journalApp.dto;

import com.example.journalApp.entity.EntryCategory;
import com.example.journalApp.entity.EntrySentiment;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class JournalEntryRequest {

    @NotBlank(message = "Title is required.")
    @Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters.")
    private String title;

    @NotBlank(message = "Content is required.")
    @Size(min = 10, max = 5000, message = "Content must be between 10 and 5000 characters.")
    private String content;

    @NotNull(message = "Sentiment is required.")
    private EntrySentiment sentiment;

    @NotNull(message = "Category is required.")
    private EntryCategory category;

    private boolean favourite;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public EntrySentiment getSentiment() {
        return sentiment;
    }

    public void setSentiment(EntrySentiment sentiment) {
        this.sentiment = sentiment;
    }

    public EntryCategory getCategory() {
        return category;
    }

    public void setCategory(EntryCategory category) {
        this.category = category;
    }

    public boolean isFavourite() {
        return favourite;
    }

    public void setFavourite(boolean favourite) {
        this.favourite = favourite;
    }
}
