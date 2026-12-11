package com.example.shop.ch1_2.step3_whichbean.ex07_primary;

import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Component
public class FreeShipping implements ShippingFee {
    public int feeFor(int total) {
        return 0;
    }
}
