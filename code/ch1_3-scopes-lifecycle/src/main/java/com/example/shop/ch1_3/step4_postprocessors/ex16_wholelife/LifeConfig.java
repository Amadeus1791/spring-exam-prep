package com.example.shop.ch1_3.step4_postprocessors.ex16_wholelife;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LifeConfig {

    @Bean
    public static Inspector inspector() {
        return new Inspector();
    }

    @Bean
    public PriceService priceService() {
        return new PriceService();
    }

    @Bean(initMethod = "open", destroyMethod = "shutdown")
    public PriceCache priceCache() {
        return new PriceCache();
    }
}
