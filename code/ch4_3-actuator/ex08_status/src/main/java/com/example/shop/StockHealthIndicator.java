package com.example.shop;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class StockHealthIndicator implements HealthIndicator {

    @Value("${shop.stock}")
    private String state;

    @Override
    public Health health() {
        return Health.status(state).build();
    }
}
