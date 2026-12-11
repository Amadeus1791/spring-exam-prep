package com.example.shop.ch1_3.step2_creation.ex07_dependson;

// Reads the prices in its constructor.
public class ProductPage {

    public ProductPage() {
        System.out.println("  ProductPage sees: " + PriceTable.PRICES);
    }

    // InjectedConfig: the page uses the Warmup object itself.
    public ProductPage(Warmup warmup) {
        System.out.println("  ProductPage sees: " + warmup.prices());
    }
}
