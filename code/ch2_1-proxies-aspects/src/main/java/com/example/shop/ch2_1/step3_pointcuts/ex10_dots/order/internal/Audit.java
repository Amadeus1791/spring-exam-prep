package com.example.shop.ch2_1.step3_pointcuts.ex10_dots.order.internal;

import org.springframework.stereotype.Component;

@Component
public class Audit {
    public void record(String text) { System.out.println("Audit: record " + text); }
}
