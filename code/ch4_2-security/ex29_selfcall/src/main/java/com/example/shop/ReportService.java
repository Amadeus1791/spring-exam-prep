package com.example.shop;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class ReportService {

    @PreAuthorize("hasRole('ADMIN')")
    public String report() {
        return "sales report";
    }

    public String summary() {
        return "summary of " + report();
    }
}
