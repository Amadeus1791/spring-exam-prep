package com.example.shop.ch1_3.step2_creation.ex07_dependson;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HiddenConfig {

    @Bean
    public ProductPage productPage() {
        return new ProductPage();
    }

    @Bean
    public Warmup warmup() {
        return new Warmup();
    }
}
