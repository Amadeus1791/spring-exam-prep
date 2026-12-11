package com.example.shop.ch1_1.questions.q6_secondconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.shop.ch1_1.domain.ProductCatalog;

@Configuration
public class ShopConfig {

    @Bean
    public ProductCatalog catalog() {
        return new ProductCatalog();
    }
}
