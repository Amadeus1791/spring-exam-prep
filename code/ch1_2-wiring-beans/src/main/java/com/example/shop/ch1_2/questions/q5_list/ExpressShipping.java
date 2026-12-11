package com.example.shop.ch1_2.questions.q5_list;

import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Component
public class ExpressShipping implements ShippingFee {
    public int feeFor(int total) {
        return 15;
    }
}
