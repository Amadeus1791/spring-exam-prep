package com.example.shop.ch1_3.step2_creation.ex06_order;

import jakarta.annotation.PreDestroy;

public class CheckoutService {

    private final PriceService priceService;

    public CheckoutService(PriceService priceService) {
        this.priceService = priceService;
        System.out.println("  CheckoutService created");
    }

    @PreDestroy
    public void stop() {
        System.out.println("  CheckoutService destroyed");
    }
}
