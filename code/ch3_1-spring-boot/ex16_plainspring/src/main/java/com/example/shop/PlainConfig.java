package com.example.shop;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PlainConfig {

    @Bean
    public ShopProperties shopProperties() {
        return new ShopProperties();
    }
}
