package com.example.shop.ch1_2.step3_whichbean.ex09_paramname;

import org.springframework.stereotype.Service;

import com.example.shop.ch1_2.domain.ShippingFee;

@Service
public class CheckoutService {
    private final ShippingFee shippingFee;

    // Two ShippingFee beans, no @Primary, no @Qualifier. The parameter is called freeShipping.
    public CheckoutService(ShippingFee freeShipping) {
        this.shippingFee = freeShipping;
    }

    public int total(int amount) {
        return amount + shippingFee.feeFor(amount);
    }
}
