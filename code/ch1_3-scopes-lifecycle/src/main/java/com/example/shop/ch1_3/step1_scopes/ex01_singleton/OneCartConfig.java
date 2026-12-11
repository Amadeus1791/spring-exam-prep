package com.example.shop.ch1_3.step1_scopes.ex01_singleton;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OneCartConfig {

    @Bean
    public Cart cart() {
        return new Cart();
    }
}
