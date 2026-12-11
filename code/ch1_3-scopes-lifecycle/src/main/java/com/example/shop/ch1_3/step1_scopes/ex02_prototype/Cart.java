package com.example.shop.ch1_3.step1_scopes.ex02_prototype;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Cart {

    private final List<String> items = new ArrayList<>();

    private final PriceService priceService;

    public Cart(PriceService priceService) {
        this.priceService = priceService;
    }

    public void add(String item) {
        items.add(item);
    }

    public List<String> items() {
        return items;
    }

    public PriceService priceService() {
        return priceService;
    }
}
