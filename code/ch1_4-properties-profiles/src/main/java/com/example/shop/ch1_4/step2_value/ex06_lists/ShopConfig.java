package com.example.shop.ch1_4.step2_value.ex06_lists;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Bean;

@Configuration
@PropertySource("classpath:ch1_4/shop.properties")
public class ShopConfig {

    @Bean
    public Brands brands() {
        return new Brands();
    }
}
