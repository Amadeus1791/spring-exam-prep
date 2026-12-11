package com.example.shop.ch1_2.step2_constructor.ex04_constructors.c_autowiredone;

import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Component
public class FlatShipping implements ShippingFee {
    public int feeFor(int total) {
        return 5;
    }
}
