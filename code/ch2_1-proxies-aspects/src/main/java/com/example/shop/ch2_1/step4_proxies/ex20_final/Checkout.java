package com.example.shop.ch2_1.step4_proxies.ex20_final;

import org.springframework.stereotype.Component;

@Component
public class Checkout {

    private String currency = "EUR";

    public String pay(int total) {
        return "paid " + total + " " + currency;
    }

    public final String payFinal(int total) {
        return "paid " + total + " " + currency;
    }
}
