package com.workshop.reportservice;

import com.workshop.reportservice.model.Report;
import com.workshop.reportservice.search.ReportSpecification;
import com.workshop.reportservice.search.SearchCriteria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ReportSearchTest {

    private ReportSpecification specification;
    private List<Report> sampleReports;

    @BeforeEach
    void setUp() {
        specification = new ReportSpecification();
        // Matches ReportDataProvider for consistency across test layers
        sampleReports = List.of(
                new Report(1L, "Annual Revenue Report", "Finance", "Alice Martin", LocalDate.of(2024, 1, 15)),
                new Report(2L, "Q3 Incident Summary", "Engineering", "Bob Chen", LocalDate.of(2024, 10, 2)),
                new Report(3L, "Employee Satisfaction Survey Results", "HR", "Carol Davis", LocalDate.of(2024, 6, 20)),
                new Report(4L, "Infrastructure Cost Analysis", "Engineering", "David Kim", LocalDate.of(2024, 3, 8)),
                new Report(5L, "Annual Compliance Review", "Legal", "Eva Rodriguez", LocalDate.of(2024, 12, 1)),
                new Report(6L, "Marketing Campaign Performance", "Marketing", "Frank Wu", LocalDate.of(2024, 9, 14)),
                new Report(7L, "Quarterly Budget Forecast", "Finance", "Grace Li", LocalDate.of(2024, 4, 30)),
                new Report(8L, "Security Audit Findings", "Engineering", "Henry Park", LocalDate.of(2024, 11, 5)),
                new Report(9L, "Customer Retention Analysis", "Marketing", "Irene Novak", LocalDate.of(2024, 7, 22)),
                new Report(10L, "Annual Training Report", "HR", "James Foster", LocalDate.of(2024, 2, 28))
        );
    }

    @Test
    void searchByKeyword_returnsMatchingReports() {
        SearchCriteria criteria = new SearchCriteria("annual", null);
        List<Report> results = specification.apply(sampleReports, criteria);

        assertThat(results).hasSize(3);
        assertThat(results).extracting(Report::getTitle)
                .containsExactlyInAnyOrder("Annual Revenue Report", "Annual Compliance Review", "Annual Training Report");
    }

    @Test
    void searchByKeyword_isCaseInsensitive() {
        SearchCriteria criteria = new SearchCriteria("BUDGET", null);
        List<Report> results = specification.apply(sampleReports, criteria);

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getTitle()).isEqualTo("Quarterly Budget Forecast");
    }

    @Test
    void searchByCategory_filtersCorrectly() {
        SearchCriteria criteria = new SearchCriteria(null, "Engineering");
        List<Report> results = specification.apply(sampleReports, criteria);

        assertThat(results).hasSize(3);
        assertThat(results).extracting(Report::getCategory)
                .containsOnly("Engineering");
    }

    @Test
    void searchByQueryAndCategory_combinesFilters() {
        SearchCriteria criteria = new SearchCriteria("annual", "Finance");
        List<Report> results = specification.apply(sampleReports, criteria);

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getTitle()).isEqualTo("Annual Revenue Report");
    }

    @Test
    void searchWithNoFilters_returnsAll() {
        SearchCriteria criteria = new SearchCriteria(null, null);
        List<Report> results = specification.apply(sampleReports, criteria);

        assertThat(results).hasSize(sampleReports.size());
    }

    @Test
    void searchWithNoMatch_returnsEmpty() {
        SearchCriteria criteria = new SearchCriteria("nonexistent", null);
        List<Report> results = specification.apply(sampleReports, criteria);

        assertThat(results).isEmpty();
    }

    @Test
    void searchWithWhitespaceAroundQuery_returnsMatchingReports() {
        SearchCriteria criteria = new SearchCriteria("  annual  ", null);
        List<Report> results = specification.apply(sampleReports, criteria);

        assertThat(results)
                .as("Search for '  annual  ' should match the same reports as 'annual'")
                .hasSize(3);
        assertThat(results).extracting(Report::getTitle)
                .containsExactlyInAnyOrder("Annual Revenue Report", "Annual Compliance Review", "Annual Training Report");
    }

    @Test
    void searchWithWhitespaceQuery_andCategoryFilter_returnsMatchingReports() {
        SearchCriteria criteria = new SearchCriteria("  annual  ", "Finance");
        List<Report> results = specification.apply(sampleReports, criteria);

        assertThat(results)
                .as("Search for '  annual  ' with category 'Finance' should still find matching reports")
                .hasSize(1);
        assertThat(results.get(0).getTitle()).isEqualTo("Annual Revenue Report");
    }
}
