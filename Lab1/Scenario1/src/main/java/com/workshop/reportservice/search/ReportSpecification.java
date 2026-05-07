package com.workshop.reportservice.search;

import com.workshop.reportservice.model.Report;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Component
public class ReportSpecification {

    public List<Report> apply(List<Report> reports, SearchCriteria criteria) {
        Predicate<Report> predicate = buildPredicate(criteria);
        return reports.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    private Predicate<Report> buildPredicate(SearchCriteria criteria) {
        Predicate<Report> predicate = report -> true;

        if (criteria.hasQuery()) {
            predicate = predicate.and(titleContains(criteria.getQuery()));
        }

        if (criteria.hasCategory()) {
            predicate = predicate.and(categoryEquals(criteria.getCategory()));
        }

        return predicate;
    }

    private Predicate<Report> titleContains(String query) {
        return report -> report.getTitle().toLowerCase().contains(query);
    }

    private Predicate<Report> categoryEquals(String category) {
        return report -> report.getCategory().equalsIgnoreCase(category);
    }
}
