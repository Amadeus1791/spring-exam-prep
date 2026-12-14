package com.example.shop.ch2_1.step3_pointcuts.ex11_star;

import org.springframework.stereotype.Component;

@Component
public class Checkout {
    public void pay(int total) { System.out.println("Checkout: pay " + total); }
    public void cancel(String reason) { System.out.println("Checkout: cancel, " + reason); }
    public void status() { System.out.println("Checkout: status"); }
}
