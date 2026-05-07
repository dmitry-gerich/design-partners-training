package com.workshop.supporttickets.search;

import com.workshop.supporttickets.model.Ticket;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Component
public class TicketSearchEngine {

    private final Map<String, Comparator<Ticket>> sortFields = Map.of(
            "createdAt", Comparator.comparing(Ticket::getCreatedAt),
            "title", Comparator.comparing(Ticket::getTitle, String.CASE_INSENSITIVE_ORDER)
    );

    public List<Ticket> search(List<Ticket> tickets, TicketSearchCriteria criteria) {
        List<Ticket> results = new ArrayList<>(tickets);

        if (criteria.getQuery() != null && !criteria.getQuery().isBlank()) {
            String q = criteria.getQuery().toLowerCase();
            results = results.stream()
                    .filter(t -> t.getTitle().toLowerCase().contains(q)
                            || t.getDescription().toLowerCase().contains(q))
                    .toList();
        }

        if (criteria.getStatus() != null && !criteria.getStatus().isBlank()) {
            String status = criteria.getStatus();
            results = results.stream()
                    .filter(t -> t.getStatus().equalsIgnoreCase(status))
                    .toList();
        }

        if (criteria.getSortBy() != null && !criteria.getSortBy().isBlank()) {
            Comparator<Ticket> comparator = sortFields.get(criteria.getSortBy());
            if (comparator != null) {
                if ("desc".equalsIgnoreCase(criteria.getDirection())) {
                    comparator = comparator.reversed();
                }
                results = results.stream().sorted(comparator).toList();
            }
        }

        return results;
    }
}
