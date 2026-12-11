package com.example.shop.ch1_3.questions.q2_trap;

import org.springframework.stereotype.Component;

@Component
public class Checkout {

    private final Cart cart;

    public Checkout(Cart cart) {
        this.cart = cart;
    }

    public Cart cart() {
        return cart;
    }
}
