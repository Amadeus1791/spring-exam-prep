package com.example.shop.ch1_3.step2_creation.ex07_dependson;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;

@Configuration
public class DependsOnConfig {

    @Bean
    @DependsOn("warmup")
    public ProductPage productPage() {
        return new ProductPage();
    }

    @Bean
    public Warmup warmup() {
        return new Warmup();
    }
}
