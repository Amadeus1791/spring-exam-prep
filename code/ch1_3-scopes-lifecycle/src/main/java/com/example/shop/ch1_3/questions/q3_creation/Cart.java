package com.example.shop.ch1_3.questions.q3_creation;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Cart {

    public Cart() {
        System.out.println("Cart");
    }
}
