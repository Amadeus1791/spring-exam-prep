package com.example.shop.ch1_3.step3_birthdeath.ex09_threeways;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CacheConfig {

    @Bean(initMethod = "open", destroyMethod = "shutdown")
    public PriceCache priceCache() {
        return new PriceCache();
    }
}
