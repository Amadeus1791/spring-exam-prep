package com.example.shop.ch1_2.step2_constructor.ex05_new;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Component
public class FieldCheckout {

    @Autowired
    private ShippingFee shippingFee;

    public int total(int amount) {
        return amount + shippingFee.feeFor(amount);
    }
}
