package com.workshop.reportservice.search;

public class SearchCriteria {

    private final String query;
    private final String category;

    public SearchCriteria(String query, String category) {
        this.query = normalizeQuery(query);
        this.category = normalizeCategory(category);
    }

    private String normalizeQuery(String raw) {
        if (raw == null || raw.isEmpty()) {
            return null;
        }
        return raw.toLowerCase();
    }

    private String normalizeCategory(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        return raw.trim();
    }

    public String getQuery() {
        return query;
    }

    public String getCategory() {
        return category;
    }

    public boolean hasQuery() {
        return query != null;
    }

    public boolean hasCategory() {
        return category != null;
    }
}
