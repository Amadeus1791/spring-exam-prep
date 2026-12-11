package com.example.shop.ch1_4.questions.q1_sources;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Bean;

@Configuration
@PropertySource("classpath:ch1_4/shop.properties")
public class ShopConfig {

    @Bean
    public Fee fee() {
        return new Fee();
    }
}
