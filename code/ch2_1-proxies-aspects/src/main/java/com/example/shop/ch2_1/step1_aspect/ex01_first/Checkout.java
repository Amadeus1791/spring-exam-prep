package com.example.shop.ch2_1.step1_aspect.ex01_first;

import org.springframework.stereotype.Component;

@Component
public class Checkout {

    public String pay(int total) {
        System.out.println("Checkout: paid " + total + " EUR");
        return "receipt " + total;
    }
}
