package com.example.shop.ch1_2.step4_optional.ex12_optional.required;

import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Component
public class Required {

    private final ShippingFee shippingFee;

    public Required(ShippingFee shippingFee) {
        this.shippingFee = shippingFee;
    }
}
