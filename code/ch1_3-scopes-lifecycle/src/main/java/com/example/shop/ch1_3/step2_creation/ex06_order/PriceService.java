package com.example.shop.ch1_3.step2_creation.ex06_order;

import jakarta.annotation.PreDestroy;

public class PriceService {

    public PriceService() {
        System.out.println("  PriceService created");
    }

    @PreDestroy
    public void stop() {
        System.out.println("  PriceService destroyed");
    }
}
