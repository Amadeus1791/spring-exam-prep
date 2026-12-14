package com.example.shop.ch1_4.step2_value.ex06b_ownconfigurer;

import org.springframework.beans.factory.annotation.Value;

public class Banner {

    @Value("${shop.nmae}")   // misspelled
    private String shopName;

    public String text() {
        return "Welcome to " + shopName;
    }
}
