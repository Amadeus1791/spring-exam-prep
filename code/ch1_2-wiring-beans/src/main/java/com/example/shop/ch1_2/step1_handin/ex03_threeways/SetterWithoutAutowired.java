package com.example.shop.ch1_2.step1_handin.ex03_threeways;

import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Component
public class SetterWithoutAutowired {
    private ShippingFee shippingFee;

    public void setShippingFee(ShippingFee shippingFee) {
        this.shippingFee = shippingFee;
    }

    public String fee() {
        return shippingFee == null ? "null" : shippingFee.feeFor(20) + " EUR";
    }
}
