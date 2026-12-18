package com.example.shop;

import org.springframework.stereotype.Component;

@Component
public class ShopClock {

    public String now() {
        return "12:00";
    }
}
