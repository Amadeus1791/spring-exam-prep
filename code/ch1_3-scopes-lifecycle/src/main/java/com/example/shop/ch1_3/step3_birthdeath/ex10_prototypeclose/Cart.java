package com.example.shop.ch1_3.step3_birthdeath.ex10_prototypeclose;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Cart {

    @PostConstruct
    public void open() {
        System.out.println("  Cart: @PostConstruct");
    }

    @PreDestroy
    public void close() {
        System.out.println("  Cart: @PreDestroy");
    }
}
