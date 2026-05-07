package com.workshop.reportservice.data;

import com.workshop.reportservice.model.Report;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class ReportDataProvider {

    private final List<Report> reports = new ArrayList<>();

    @PostConstruct
    void init() {
        reports.add(new Report(1L, "Annual Revenue Report",
                "Finance", "Alice Martin", LocalDate.of(2024, 1, 15)));
        reports.add(new Report(2L, "Q3 Incident Summary",
                "Engineering", "Bob Chen", LocalDate.of(2024, 10, 2)));
        reports.add(new Report(3L, "Employee Satisfaction Survey Results",
                "HR", "Carol Davis", LocalDate.of(2024, 6, 20)));
        reports.add(new Report(4L, "Infrastructure Cost Analysis",
                "Engineering", "David Kim", LocalDate.of(2024, 3, 8)));
        reports.add(new Report(5L, "Annual Compliance Review",
                "Legal", "Eva Rodriguez", LocalDate.of(2024, 12, 1)));
        reports.add(new Report(6L, "Marketing Campaign Performance",
                "Marketing", "Frank Wu", LocalDate.of(2024, 9, 14)));
        reports.add(new Report(7L, "Quarterly Budget Forecast",
                "Finance", "Grace Li", LocalDate.of(2024, 4, 30)));
        reports.add(new Report(8L, "Security Audit Findings",
                "Engineering", "Henry Park", LocalDate.of(2024, 11, 5)));
        reports.add(new Report(9L, "Customer Retention Analysis",
                "Marketing", "Irene Novak", LocalDate.of(2024, 7, 22)));
        reports.add(new Report(10L, "Annual Training Report",
                "HR", "James Foster", LocalDate.of(2024, 2, 28)));
    }

    public List<Report> getAll() {
        return Collections.unmodifiableList(reports);
    }
}
