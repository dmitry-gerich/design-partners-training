package com.workshop.tasktracker;

import java.util.List;

public class Task {

    private final Long id;
    private final String title;
    private final String description;
    private final TaskStatus status;
    private final List<String> tags;

    public Task(Long id, String title, String description, TaskStatus status, List<String> tags) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.tags = tags;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public List<String> getTags() {
        return tags;
    }
}
