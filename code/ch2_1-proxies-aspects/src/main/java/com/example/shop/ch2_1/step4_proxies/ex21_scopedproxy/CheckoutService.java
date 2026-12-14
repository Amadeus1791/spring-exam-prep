package com.example.shop.ch2_1.step4_proxies.ex21_scopedproxy;

import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private final Cart cart;   // injected once

    public CheckoutService(Cart cart) {
        this.cart = cart;
    }

    public void buy(String item) {
        cart.add(item);
    }

    public String cartClass() {
        return cart.getClass().getSimpleName();
    }
}
