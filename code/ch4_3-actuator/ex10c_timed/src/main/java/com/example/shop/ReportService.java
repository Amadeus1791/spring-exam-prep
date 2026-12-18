package com.example.shop;

import io.micrometer.core.annotation.Timed;
import org.springframework.stereotype.Service;

@Service
public class ReportService {

    @Timed("shop.report")
    public String report() {
        return "report";
    }
}
