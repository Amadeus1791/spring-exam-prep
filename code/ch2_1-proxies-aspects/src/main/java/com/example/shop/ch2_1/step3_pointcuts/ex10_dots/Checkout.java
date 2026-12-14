package com.example.shop.ch2_1.step3_pointcuts.ex10_dots;

import org.springframework.stereotype.Component;

@Component
public class Checkout {
    public void pay(int total) { System.out.println("Checkout: pay " + total); }
}
