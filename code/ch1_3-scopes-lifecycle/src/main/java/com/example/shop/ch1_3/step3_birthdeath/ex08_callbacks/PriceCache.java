package com.example.shop.ch1_3.step3_birthdeath.ex08_callbacks;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PriceCache {

    @Autowired
    private PriceService priceService;

    public PriceCache() {
        System.out.println("  constructor, priceService: " + priceService);
    }

    @PostConstruct
    public void load() {
        System.out.println("  @PostConstruct, priceService set: " + (priceService != null));
    }

    @PreDestroy
    private void clear() {
        System.out.println("  @PreDestroy: cache cleared");
    }
}
