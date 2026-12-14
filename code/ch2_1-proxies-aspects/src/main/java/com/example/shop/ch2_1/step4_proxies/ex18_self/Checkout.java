package com.example.shop.ch2_1.step4_proxies.ex18_self;

import org.springframework.stereotype.Component;

@Component
public class Checkout {

    public String pay(int total) {
        System.out.println("Checkout: paid " + total + " EUR");
        return "receipt " + total;
    }

    public void placeOrder(int total) {
        System.out.println("Checkout: order placed");
        pay(total);   // the same as this.pay(total)
    }
}
