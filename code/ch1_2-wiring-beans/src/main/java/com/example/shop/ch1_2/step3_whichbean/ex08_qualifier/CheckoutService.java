package com.example.shop.ch1_2.step3_whichbean.ex08_qualifier;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;

import com.example.shop.ch1_2.domain.ShippingFee;

@Service
public class CheckoutService {
    private final ShippingFee shippingFee;

    public CheckoutService(@Qualifier("freeShipping") ShippingFee shippingFee) {
        this.shippingFee = shippingFee;
    }

    public int total(int amount) {
        return amount + shippingFee.feeFor(amount);
    }
}
