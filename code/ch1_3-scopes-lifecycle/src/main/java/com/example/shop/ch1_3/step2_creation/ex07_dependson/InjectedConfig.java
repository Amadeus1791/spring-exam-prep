package com.example.shop.ch1_3.step2_creation.ex07_dependson;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InjectedConfig {

    @Bean
    public ProductPage productPage(Warmup warmup) {
        return new ProductPage(warmup);
    }

    @Bean
    public Warmup warmup() {
        return new Warmup();
    }
}
