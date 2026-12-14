package com.example.shop.ch2_1.step3_pointcuts.ex13_annotation;

import org.springframework.stereotype.Component;

@Component
public class Stock {

    @Audited
    public void reserve(int count) { System.out.println("Stock: reserve " + count); }
}
