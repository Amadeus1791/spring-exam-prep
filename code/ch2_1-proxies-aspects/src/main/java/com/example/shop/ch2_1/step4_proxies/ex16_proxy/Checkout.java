package com.example.shop.ch2_1.step4_proxies.ex16_proxy;

import org.springframework.stereotype.Component;

@Component
public class Checkout {

    public String pay(int total) {
        System.out.println("Checkout: paid " + total + " EUR");
        return "receipt " + total;
    }
}
