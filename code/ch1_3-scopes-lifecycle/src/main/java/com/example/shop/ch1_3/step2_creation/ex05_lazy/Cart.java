package com.example.shop.ch1_3.step2_creation.ex05_lazy;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Cart {

    public Cart() {
        System.out.println("  Cart created");
    }
}
