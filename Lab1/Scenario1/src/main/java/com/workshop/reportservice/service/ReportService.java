package com.workshop.reportservice.service;

import com.workshop.reportservice.data.ReportDataProvider;
import com.workshop.reportservice.model.Report;
import com.workshop.reportservice.search.ReportSpecification;
import com.workshop.reportservice.search.SearchCriteria;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    private final ReportDataProvider dataProvider;
    private final ReportSpecification specification;

    public ReportService(ReportDataProvider dataProvider, ReportSpecification specification) {
        this.dataProvider = dataProvider;
        this.specification = specification;
    }

    public List<Report> search(SearchCriteria criteria) {
        List<Report> all = dataProvider.getAll();
        return specification.apply(all, criteria);
    }
}
