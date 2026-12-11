package com.example.shop.ch1_3.questions.q5_close;

import jakarta.annotation.PreDestroy;

public class Basket {

    @PreDestroy
    public void empty() {
        System.out.println("Basket: @PreDestroy");
    }
}
