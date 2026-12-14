package com.example.shop.ch2_1.questions.q1_terms;

import org.springframework.stereotype.Component;

@Component
public class Stock {
    public void reserve(int amount) { System.out.println("Stock: reserve " + amount); }
}
