package com.example.shop.ch1_3.step2_creation.ex05_lazy;

import org.springframework.stereotype.Component;

@Component
public class StockFeed {

    public StockFeed() {
        System.out.println("  StockFeed created");
    }
}
