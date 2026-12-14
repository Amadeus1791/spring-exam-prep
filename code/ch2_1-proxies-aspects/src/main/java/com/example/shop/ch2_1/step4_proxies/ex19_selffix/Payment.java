package com.example.shop.ch2_1.step4_proxies.ex19_selffix;

import org.springframework.stereotype.Component;

@Component
public class Payment {

    public String pay(int total) {
        System.out.println("Payment: paid " + total + " EUR");
        return "receipt " + total;
    }
}
