package com.example.shop.ch1_3.step4_postprocessors.ex17c_ownautowired;

import org.springframework.stereotype.Component;

@Component
public class Checkout {

    @Fill
    private PriceService prices;

    public int total(int count) {
        return prices.price() * count;
    }
}
