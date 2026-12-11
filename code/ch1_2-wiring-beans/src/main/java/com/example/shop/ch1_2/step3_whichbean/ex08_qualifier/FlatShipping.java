package com.example.shop.ch1_2.step3_whichbean.ex08_qualifier;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Primary
@Component
public class FlatShipping implements ShippingFee {
    public int feeFor(int total) {
        return 5;
    }
}
