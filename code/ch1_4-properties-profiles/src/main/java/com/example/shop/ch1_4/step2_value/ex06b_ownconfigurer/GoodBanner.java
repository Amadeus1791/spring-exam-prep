package com.example.shop.ch1_4.step2_value.ex06b_ownconfigurer;

import org.springframework.beans.factory.annotation.Value;

public class GoodBanner {

    @Value("${shop.name}")
    private String shopName;

    public String text() {
        return "Welcome to " + shopName;
    }
}
