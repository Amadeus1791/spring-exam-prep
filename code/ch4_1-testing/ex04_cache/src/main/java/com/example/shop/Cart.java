package com.example.shop;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private final List<String> items = new ArrayList<>();

    public Cart() {
        System.out.println("new Cart");
    }

    public void add(String item) {
        items.add(item);
    }

    public int size() {
        return items.size();
    }
}
