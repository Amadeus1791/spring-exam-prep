package com.example.shop.ch1_3.questions.q4_initorder;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StockConfig {

    @Bean(initMethod = "load")
    public Stock stock() {
        return new Stock();
    }
}
