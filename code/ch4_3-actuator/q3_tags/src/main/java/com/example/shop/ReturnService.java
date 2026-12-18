package com.example.shop;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

@Service
public class ReturnService {

    private final MeterRegistry registry;

    public ReturnService(MeterRegistry registry) {
        this.registry = registry;
    }

    public void giveBack(String reason) {
        registry.counter("shop.returns", "reason", reason).increment();
    }
}
