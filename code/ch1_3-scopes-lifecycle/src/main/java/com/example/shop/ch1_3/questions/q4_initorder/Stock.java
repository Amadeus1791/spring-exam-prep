package com.example.shop.ch1_3.questions.q4_initorder;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.InitializingBean;

public class Stock implements InitializingBean {

    public Stock() {
        System.out.print("A ");
    }

    @Override
    public void afterPropertiesSet() {
        System.out.print("B ");
    }

    @PostConstruct
    public void check() {
        System.out.print("C ");
    }

    public void load() {
        System.out.print("D ");
    }
}
