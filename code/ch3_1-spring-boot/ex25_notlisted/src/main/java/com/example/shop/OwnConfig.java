package com.example.shop;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.example.starter.PriceFormatter;

@Configuration
@Profile("own")
public class OwnConfig {

    @Bean
    public PriceFormatter myFormatter() {
        return new PriceFormatter("USD");
    }
}
