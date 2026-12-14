package com.example.shop.ch2_1.step3_pointcuts.ex11_star;

import org.springframework.stereotype.Component;

@Component
public class Stock {
    public void reserve(int count) { System.out.println("Stock: reserve " + count); }
}
