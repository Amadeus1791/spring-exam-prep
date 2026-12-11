package com.example.shop.ch1_2.step4_optional.ex13_cycle.a_constructor;

import org.springframework.stereotype.Component;

@Component
public class Checkout {
    private final Cart cart;

    public Checkout(Cart cart) {
        this.cart = cart;
    }
}
