package com.example.shop;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ShopInfo {

    @Value("${shop.name}")
    private String name;

    public String name() {
        return name;
    }
}
