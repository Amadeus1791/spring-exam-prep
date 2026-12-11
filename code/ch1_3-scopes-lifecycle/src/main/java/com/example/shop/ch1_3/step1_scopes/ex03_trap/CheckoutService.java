package com.example.shop.ch1_3.step1_scopes.ex03_trap;

import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private final Cart cart;   // a prototype

    public CheckoutService(Cart cart) {
        this.cart = cart;
    }

    public Cart newCart() {
        return cart;
    }
}
