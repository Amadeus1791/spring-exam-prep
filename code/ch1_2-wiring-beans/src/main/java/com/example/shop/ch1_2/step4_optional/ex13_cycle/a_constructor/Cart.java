package com.example.shop.ch1_2.step4_optional.ex13_cycle.a_constructor;

import org.springframework.stereotype.Component;

@Component
public class Cart {
    private final Checkout checkout;

    public Cart(Checkout checkout) {
        this.checkout = checkout;
    }
}
