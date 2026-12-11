package com.example.shop.ch1_2.step1_handin.ex02_beanparam;

import com.example.shop.ch1_2.domain.ShippingFee;

// No annotation: the @Bean method creates it.
public class CheckoutService {

    private final ShippingFee shippingFee;

    public CheckoutService(ShippingFee shippingFee) {
        this.shippingFee = shippingFee;
    }

    public int total(int amount) {
        return amount + shippingFee.feeFor(amount);
    }
}
