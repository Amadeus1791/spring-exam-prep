package com.example.shop.ch2_1.step3_pointcuts.ex10_dots.order;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    public void place(int amount) { System.out.println("OrderService: place " + amount); }
}
