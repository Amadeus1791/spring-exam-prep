package com.example.shop.ch1_3.step1_scopes.ex03_trap;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

// Fix 1: ask the container through an ObjectProvider.
@Service
public class ProviderCheckout {

    private final ObjectProvider<Cart> carts;

    public ProviderCheckout(ObjectProvider<Cart> carts) {
        this.carts = carts;
    }

    public Cart newCart() {
        return carts.getObject();   // asks the container every time
    }
}
