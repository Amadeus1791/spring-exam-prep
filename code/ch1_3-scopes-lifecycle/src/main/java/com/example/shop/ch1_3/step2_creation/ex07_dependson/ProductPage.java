package com.example.shop.ch1_3.step2_creation.ex07_dependson;

// Reads the price table in its constructor.
public class ProductPage {

    public ProductPage() {
        System.out.println("  ProductPage sees: " + PriceTable.PRICES);
    }

    public ProductPage(Warmup warmup) {
        System.out.println("  ProductPage sees: " + PriceTable.PRICES);
    }
}
