package com.example.shop.ch1_4.step2_value.ex04_typo;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Bean;

@Configuration
@PropertySource("classpath:ch1_4/shop.properties")
public class PlainConfig {

    @Bean
    public Banner banner() {
        return new Banner();
    }
}
