package com.example.shop.ch2_1.step3_pointcuts.ex12_named;

import org.springframework.stereotype.Component;

@Component
public class Checkout {
    public void pay(int total) { System.out.println("Checkout: pay " + total); }
    public void cancel(String reason) { System.out.println("Checkout: cancel, " + reason); }
    public void refund(int total) { System.out.println("Checkout: refund " + total); }
}
