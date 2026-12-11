package com.example.shop.ch1_3.step4_postprocessors.ex17_plainfactory;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;

// Field injection: the object can exist without its fee.
public class FieldCheckout {

    @Autowired
    private FlatFee fee;

    @PostConstruct
    public void ready() {
        System.out.println("  FieldCheckout: @PostConstruct ran");
    }

    public FlatFee fee() {
        return fee;
    }
}
