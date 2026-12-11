package com.example.shop.ch1_2.step1_handin.ex01_methodcall;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FullConfig {

    @Bean
    public Catalog catalog() {
        return new Catalog();
    }

    @Bean
    public PriceService priceService() {
        return new PriceService(catalog());
    }

    @Bean
    public StockService stockService() {
        return new StockService(catalog());
    }
}
