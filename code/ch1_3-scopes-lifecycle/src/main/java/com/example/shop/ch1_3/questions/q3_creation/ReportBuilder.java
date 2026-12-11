package com.example.shop.ch1_3.questions.q3_creation;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class ReportBuilder {

    public ReportBuilder() {
        System.out.println("ReportBuilder");
    }
}
