package com.example.shop.ch2_1.step3_pointcuts.ex15_args;

import org.springframework.stereotype.Component;

@Component
public class Catalog {

    public void restock(int quantity) {
        System.out.println("  Catalog.restock " + quantity);
    }

    public void note(Object value) {
        System.out.println("  Catalog.note " + value);
    }
}
