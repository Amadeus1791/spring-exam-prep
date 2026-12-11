package com.example.shop.ch1_3.step2_creation.ex07_dependson;

import java.util.ArrayList;
import java.util.List;

// Loads the prices: into its own list and into the static price table.
public class Warmup {

    private final List<String> prices = new ArrayList<>();

    public Warmup() {
        prices.add("MacBook 1199 EUR");
        PriceTable.PRICES.addAll(prices);
        System.out.println("  Warmup: prices loaded");
    }

    public List<String> prices() {
        return prices;
    }
}
