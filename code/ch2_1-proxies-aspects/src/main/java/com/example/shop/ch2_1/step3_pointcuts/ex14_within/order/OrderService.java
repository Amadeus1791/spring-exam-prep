package com.example.shop.ch2_1.step3_pointcuts.ex14_within.order;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public void place() {
        System.out.println("  OrderService.place");
    }
}
