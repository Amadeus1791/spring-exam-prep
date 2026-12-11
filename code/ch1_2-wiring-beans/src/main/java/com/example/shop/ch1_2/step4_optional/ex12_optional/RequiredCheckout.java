package com.example.shop.ch1_2.step4_optional.ex12_optional;

import com.example.shop.ch1_2.domain.ShippingFee;

// Way 1: a plain constructor parameter. The bean must be there.
public class RequiredCheckout implements Checkout {

    private final ShippingFee shippingFee;

    public RequiredCheckout(ShippingFee shippingFee) {
        this.shippingFee = shippingFee;
    }

    @Override
    public int total(int amount) {
        return amount + shippingFee.feeFor(amount);
    }
}
