package com.example.shop.ch1_3.step1_scopes.ex03_trap;

import org.springframework.stereotype.Service;

@Service
public class ProxyCheckout {

    private final ProxyCart cart;   // injected once: the stand-in

    public ProxyCheckout(ProxyCart cart) {
        this.cart = cart;
    }

    public ProxyCart newCart() {
        return cart;
    }
}
