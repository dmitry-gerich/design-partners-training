package com.workshop.supporttickets.model;

import java.time.LocalDateTime;

public class Ticket {

    private final String id;
    private final String title;
    private final String description;
    private final String status;
    private final Priority priority;
    private final String assignee;
    private final LocalDateTime createdAt;

    public Ticket(String id, String title, String description, String status,
                  Priority priority, String assignee, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.assignee = assignee;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }

    public String getTitle() { return title; }

    public String getDescription() { return description; }

    public String getStatus() { return status; }

    public Priority getPriority() { return priority; }

    public String getAssignee() { return assignee; }

    public LocalDateTime getCreatedAt() { return createdAt; }
}
