package com.example.shop;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class PaymentHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {
        return Health.outOfService().withDetail("provider", "maintenance").build();
    }
}
