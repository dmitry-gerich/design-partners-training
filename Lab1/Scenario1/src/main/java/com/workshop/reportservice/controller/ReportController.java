package com.workshop.reportservice.controller;

import com.workshop.reportservice.model.Report;
import com.workshop.reportservice.search.SearchCriteria;
import com.workshop.reportservice.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@Tag(name = "Reports", description = "Report search and retrieval")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping
    @Operation(summary = "Search reports", description = "Search reports by title keyword and optional category filter")
    public ResponseEntity<List<Report>> search(
            @Parameter(description = "Title search keyword")
            @RequestParam(required = false) String query,
            @Parameter(description = "Category filter")
            @RequestParam(required = false) String category) {

        SearchCriteria criteria = new SearchCriteria(query, category);
        List<Report> results = reportService.search(criteria);
        return ResponseEntity.ok(results);
    }
}
