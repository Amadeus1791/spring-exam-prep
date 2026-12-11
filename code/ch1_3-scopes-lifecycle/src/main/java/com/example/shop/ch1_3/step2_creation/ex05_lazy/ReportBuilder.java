package com.example.shop.ch1_3.step2_creation.ex05_lazy;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class ReportBuilder {

    public ReportBuilder() {
        System.out.println("  ReportBuilder created");
    }
}
