package com.example.shop.ch1_4.step2_value.ex06b_ownconfigurer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:ch1_4/shop.properties")
public class GoodConfig {

    @Bean
    public GoodBanner banner() {
        return new GoodBanner();
    }

    @Bean
    public static StrictPlaceholders strict() {
        return new StrictPlaceholders();
    }
}
