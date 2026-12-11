package com.example.shop.ch1_3.step2_creation.ex07_dependson;

// Fills the price table.
public class Warmup {

    public Warmup() {
        PriceTable.PRICES.add("MacBook 1199 EUR");
        System.out.println("  Warmup: prices loaded");
    }
}
