package com.example.shop.ch1_1.domain;

public class FreeShippingOver implements ShippingFee {

    private final int limit;

    public FreeShippingOver(int limit) {
        this.limit = limit;
    }

    @Override
    public int feeFor(int total) {
        if (total >= limit) {
            return 0;
        }
        return 5;
    }
}
