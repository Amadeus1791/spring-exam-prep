package com.example.shop;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import java.time.Duration;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private final MeterRegistry registry;

    public CheckoutService(MeterRegistry registry) {
        this.registry = registry;
    }

    // the duration is passed in, so the output stays the same in every run
    public void checkout(long millis) {
        Timer timer = registry.timer("shop.checkout");
        timer.record(Duration.ofMillis(millis));
    }
}
