package com.example.shop.ch1_3.step4_postprocessors.ex17c_ownautowired;

import org.springframework.stereotype.Component;

@Component
public class PriceService {

    public int price() {
        return 10;
    }
}
