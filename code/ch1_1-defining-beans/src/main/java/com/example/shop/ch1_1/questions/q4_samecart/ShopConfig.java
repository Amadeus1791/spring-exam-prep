package com.example.shop.ch1_1.questions.q4_samecart;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ShopConfig {

    @Bean
    public Cart cart() {
        return new Cart();
    }
}
