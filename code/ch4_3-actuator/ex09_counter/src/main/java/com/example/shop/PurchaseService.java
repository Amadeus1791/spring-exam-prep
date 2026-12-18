package com.example.shop;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

@Service
public class PurchaseService {

    private final MeterRegistry registry;

    public PurchaseService(MeterRegistry registry) {
        this.registry = registry;
    }

    public void buy(String brand) {
        registry.counter("shop.purchases", "brand", brand).increment();
    }
}
