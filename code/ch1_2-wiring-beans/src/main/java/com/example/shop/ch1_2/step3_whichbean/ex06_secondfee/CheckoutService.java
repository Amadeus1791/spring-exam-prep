package com.example.shop.ch1_2.step3_whichbean.ex06_secondfee;

import org.springframework.stereotype.Service;

import com.example.shop.ch1_2.domain.ShippingFee;

@Service
public class CheckoutService {
    private final ShippingFee shippingFee;

    public CheckoutService(ShippingFee shippingFee) {
        this.shippingFee = shippingFee;
    }

    public int total(int amount) {
        return amount + shippingFee.feeFor(amount);
    }
}
