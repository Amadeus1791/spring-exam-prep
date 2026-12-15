package com.example.shop.data;

import java.util.List;

/** The five products of the shop, saved at the start of every example. */
public class SampleData {

    public static List<Product> products() {
        return List.of(
                new Product("MacBook Air 13", "Apple", 1199),
                new Product("ThinkPad X1 Carbon", "Lenovo", 1799),
                new Product("LG OLED TV 55", "LG", 1299),
                new Product("iPad Air", "Apple", 699),
                new Product("Sony WH-1000XM5", "Sony", 379));
    }
}
