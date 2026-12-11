package com.example.shop.ch1_2.step3_whichbean.ex11_inject;

import jakarta.inject.Named;

import com.example.shop.ch1_2.domain.ShippingFee;

// @Named on a class: like @Component
@Named
public class FlatShipping implements ShippingFee {
    public int feeFor(int total) {
        return 5;
    }
}
