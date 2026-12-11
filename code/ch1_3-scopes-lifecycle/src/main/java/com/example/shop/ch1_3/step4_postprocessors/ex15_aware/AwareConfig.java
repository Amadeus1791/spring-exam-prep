package com.example.shop.ch1_3.step4_postprocessors.ex15_aware;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AwareConfig {

    @Bean
    public PriceService priceService() {
        return new PriceService();
    }

    @Bean
    public ShopInfo shopInfo() {
        return new ShopInfo();
    }
}
