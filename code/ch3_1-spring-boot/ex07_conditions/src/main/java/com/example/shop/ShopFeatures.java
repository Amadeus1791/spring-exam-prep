package com.example.shop;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ShopFeatures {

    @Bean
    @ConditionalOnProperty(name = "shop.express", havingValue = "true")
    public String expressDelivery() {
        return "express";
    }

    @Bean
    @ConditionalOnClass(name = "org.h2.Driver")
    public String databaseExport() {
        return "database";
    }

    @Bean
    @ConditionalOnMissingClass("org.h2.Driver")
    public String csvExport() {
        return "csv";
    }
}
