package com.example.shop.ch2_1.questions.q2_switch;

import org.springframework.stereotype.Component;

@Component
public class Checkout {

    public void pay(int total) {
        System.out.println("Checkout: paid " + total + " EUR");
    }
}
