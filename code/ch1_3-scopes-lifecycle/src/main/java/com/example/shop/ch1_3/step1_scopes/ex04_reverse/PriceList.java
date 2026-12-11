package com.example.shop.ch1_3.step1_scopes.ex04_reverse;

import org.springframework.stereotype.Component;

@Component
public class PriceList {

    private static int created;

    private final int number;

    public PriceList() {
        created++;
        number = created;
    }

    public int number() {
        return number;
    }
}
