package com.example.shop.ch1_2.questions.q6_optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Component
public class Checkout {

    @Autowired(required = false)
    private ShippingFee shippingFee;

    public int total(int amount) {
        if (shippingFee == null) {
            return amount;
        }
        return amount + shippingFee.feeFor(amount);
    }
}
