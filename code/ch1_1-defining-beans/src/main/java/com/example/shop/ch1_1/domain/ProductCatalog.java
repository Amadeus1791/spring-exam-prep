package com.example.shop.ch1_1.domain;

import java.util.Map;

public class ProductCatalog {

    private final Map<String, Integer> prices = Map.of(
            "MacBook Air 13", 1199,
            "LG OLED TV 55", 1299,
            "ThinkPad X1 Carbon", 1799);

    public int priceOf(String product) {
        return prices.get(product);
    }
}
