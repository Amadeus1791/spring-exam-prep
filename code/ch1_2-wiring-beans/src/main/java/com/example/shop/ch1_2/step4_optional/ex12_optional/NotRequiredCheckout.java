package com.example.shop.ch1_2.step4_optional.ex12_optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.shop.ch1_2.domain.ShippingFee;

// Way 2: without a bean, Spring does not call the setter.
public class NotRequiredCheckout implements Checkout {

    private ShippingFee shippingFee;

    @Autowired(required = false)
    public void setShippingFee(ShippingFee shippingFee) {
        this.shippingFee = shippingFee;
    }

    @Override
    public int total(int amount) {
        if (shippingFee == null) {
            return amount;
        }
        return amount + shippingFee.feeFor(amount);
    }
}
