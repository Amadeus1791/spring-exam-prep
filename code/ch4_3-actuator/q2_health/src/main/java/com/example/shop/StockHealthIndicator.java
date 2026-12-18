package com.example.shop;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class StockHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {
        return Health.up().withDetail("items", 42).build();
    }
}
