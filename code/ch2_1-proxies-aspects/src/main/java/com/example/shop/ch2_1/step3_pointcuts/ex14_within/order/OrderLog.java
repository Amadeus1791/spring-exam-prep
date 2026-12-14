package com.example.shop.ch2_1.step3_pointcuts.ex14_within.order;

import org.springframework.stereotype.Component;

@Component
public class OrderLog {

    public void write() {
        System.out.println("  OrderLog.write");
    }
}
