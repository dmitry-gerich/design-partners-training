package com.workshop.reportservice.model;

import java.time.LocalDate;

public class Report {

    private final Long id;
    private final String title;
    private final String category;
    private final String author;
    private final LocalDate createdDate;

    public Report(Long id, String title, String category, String author, LocalDate createdDate) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.author = author;
        this.createdDate = createdDate;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getAuthor() {
        return author;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }
}
