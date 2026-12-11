package com.example.shop.ch1_3.step2_creation.ex06_order;

import jakarta.annotation.PreDestroy;

public class Newsletter {

    public Newsletter() {
        System.out.println("  Newsletter created");
    }

    @PreDestroy
    public void stop() {
        System.out.println("  Newsletter destroyed");
    }
}
