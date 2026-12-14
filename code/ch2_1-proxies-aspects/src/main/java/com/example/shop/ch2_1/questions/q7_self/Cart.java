package com.example.shop.ch2_1.questions.q7_self;

import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class Cart {

    public void add(String product) {
        System.out.println("add " + product);
    }

    public void addAll(List<String> products) {
        for (String product : products) {
            add(product);
        }
    }
}
