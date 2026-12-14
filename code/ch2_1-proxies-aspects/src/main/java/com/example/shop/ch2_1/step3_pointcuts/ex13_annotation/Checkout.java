package com.example.shop.ch2_1.step3_pointcuts.ex13_annotation;

import org.springframework.stereotype.Component;

@Component
public class Checkout {

    @Audited
    public void pay(int total) { System.out.println("Checkout: pay " + total); }

    public void status() { System.out.println("Checkout: status"); }
}
