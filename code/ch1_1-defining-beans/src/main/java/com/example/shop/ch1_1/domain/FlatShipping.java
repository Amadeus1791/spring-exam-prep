package com.example.shop.ch1_1.domain;

public class FlatShipping implements ShippingFee {

    @Override
    public int feeFor(int total) {
        return 5;
    }
}
