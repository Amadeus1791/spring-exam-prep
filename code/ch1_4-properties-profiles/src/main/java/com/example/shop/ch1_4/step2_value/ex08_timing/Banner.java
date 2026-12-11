package com.example.shop.ch1_4.step2_value.ex08_timing;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Banner {

    public Banner(@Value("${shop.name}") String shopName) {
        System.out.println("  Banner created with: " + shopName);
    }
}
