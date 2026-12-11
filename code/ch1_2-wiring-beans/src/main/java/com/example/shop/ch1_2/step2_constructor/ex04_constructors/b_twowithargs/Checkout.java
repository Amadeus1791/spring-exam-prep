package com.example.shop.ch1_2.step2_constructor.ex04_constructors.b_twowithargs;

import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Component
public class Checkout {
    private final ShippingFee shippingFee;

    public Checkout(ShippingFee shippingFee) {
        this.shippingFee = shippingFee;
        System.out.println("  constructor with ShippingFee");
    }

    public Checkout(ShippingFee shippingFee, String currency) {
        this.shippingFee = shippingFee;
        System.out.println("  constructor with ShippingFee and String");
    }
}
