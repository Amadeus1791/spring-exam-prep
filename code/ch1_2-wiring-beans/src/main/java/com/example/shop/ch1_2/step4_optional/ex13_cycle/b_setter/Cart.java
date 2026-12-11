package com.example.shop.ch1_2.step4_optional.ex13_cycle.b_setter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Cart {
    private Checkout checkout;

    @Autowired
    public void setCheckout(Checkout checkout) {
        this.checkout = checkout;
    }
}
