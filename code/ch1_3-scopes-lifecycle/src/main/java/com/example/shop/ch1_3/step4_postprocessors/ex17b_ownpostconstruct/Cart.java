package com.example.shop.ch1_3.step4_postprocessors.ex17b_ownpostconstruct;

import org.springframework.stereotype.Component;

@Component
public class Cart {

    @Ready
    public void fill() {
        System.out.println("  Cart: fill()");
    }
}
