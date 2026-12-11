package com.example.shop.ch1_3.questions.q3_creation;

import org.springframework.stereotype.Component;

@Component
public class Dashboard {

    public Dashboard(ReportBuilder reportBuilder) {
        System.out.println("Dashboard");
    }
}
