package com.example.shop.ch1_2.step4_optional.ex12_optional;

import com.example.shop.ch1_2.domain.ShippingFee;

public class FlatFee implements ShippingFee {

    @Override
    public int feeFor(int total) {
        return 5;
    }
}
