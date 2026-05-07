package com.workshop.supporttickets.search;

public class TicketSearchCriteria {

    private String query;
    private String status;
    private String sortBy;
    private String direction;

    public String getQuery() { return query; }

    public void setQuery(String query) { this.query = query; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public String getSortBy() { return sortBy; }

    public void setSortBy(String sortBy) { this.sortBy = sortBy; }

    public String getDirection() { return direction; }

    public void setDirection(String direction) { this.direction = direction; }
}
