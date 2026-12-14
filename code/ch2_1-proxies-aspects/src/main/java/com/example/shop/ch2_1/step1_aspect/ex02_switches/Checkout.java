package com.example.shop.ch2_1.step1_aspect.ex02_switches;
public class Checkout {

    public String pay(int total) {
        System.out.println("Checkout: paid " + total + " EUR");
        return "receipt " + total;
    }
}
