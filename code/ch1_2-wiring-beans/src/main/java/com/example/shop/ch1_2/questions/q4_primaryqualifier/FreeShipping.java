package com.example.shop.ch1_2.questions.q4_primaryqualifier;

import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Component
public class FreeShipping implements ShippingFee {
    public int feeFor(int total) {
        return 0;
    }
}
