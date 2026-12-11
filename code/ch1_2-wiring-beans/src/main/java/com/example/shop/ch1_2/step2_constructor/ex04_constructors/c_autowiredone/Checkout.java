package com.example.shop.ch1_2.step2_constructor.ex04_constructors.c_autowiredone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Component
public class Checkout {
    private final ShippingFee shippingFee;

    public Checkout() {
        this.shippingFee = null;
        System.out.println("  no-arg constructor");
    }

    @Autowired
    public Checkout(ShippingFee shippingFee) {
        this.shippingFee = shippingFee;
        System.out.println("  constructor with ShippingFee");
    }
}
