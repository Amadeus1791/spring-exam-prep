package com.example.shop.ch1_1.domain;

import java.util.Map;

public class ProductCatalog {

    private final Map<String, Integer> prices = Map.of(
            "USB-C cable 1 m", 9,
            "Mini HDMI cable", 24,
            "65 W charger", 39);

    public int priceOf(String product) {
        return prices.get(product);
    }
}
