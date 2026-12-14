package com.example.shop.ch2_1.step4_proxies.ex19_selffix;

import org.springframework.stereotype.Component;

@Component
public class Checkout {

    private final Payment payment;

    public Checkout(Payment payment) {
        this.payment = payment;
    }

    public void placeOrder(int total) {
        System.out.println("Checkout: order placed");
        payment.pay(total);   // a call on another bean: through its proxy
    }
}
