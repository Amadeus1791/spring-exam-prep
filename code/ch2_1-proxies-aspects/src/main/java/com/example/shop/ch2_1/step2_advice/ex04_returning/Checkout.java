package com.example.shop.ch2_1.step2_advice.ex04_returning;

import org.springframework.stereotype.Component;

@Component
public class Checkout {

    public String pay(int total) {
        if (total <= 0) {
            throw new IllegalArgumentException("total must be positive: " + total);
        }
        System.out.println("Checkout: paid " + total + " EUR");
        return "receipt " + total;
    }
}
