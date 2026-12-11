package com.example.shop.ch1_3.step2_creation.ex06_order;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderConfig {

    @Bean
    public CheckoutService checkoutService(PriceService priceService) {
        return new CheckoutService(priceService);
    }

    @Bean
    public Newsletter newsletter() {
        return new Newsletter();
    }

    @Bean
    public PriceService priceService() {
        return new PriceService();
    }
}
