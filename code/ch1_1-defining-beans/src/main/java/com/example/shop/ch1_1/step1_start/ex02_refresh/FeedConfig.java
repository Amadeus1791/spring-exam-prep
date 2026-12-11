package com.example.shop.ch1_1.step1_start.ex02_refresh;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeedConfig {

    @Bean
    public StockFeed stockFeed() {
        return new StockFeed();
    }
}
