package com.example.shop;

import io.micrometer.core.instrument.MeterRegistry;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class Cart {

    private final List<String> items = new ArrayList<>();

    public Cart(MeterRegistry registry) {
        registry.gauge("shop.cart.items", items, List::size);
    }

    public void add(String item) {
        items.add(item);
    }
}
