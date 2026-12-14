package com.example.shop.ch2_1.step3_pointcuts.ex15_args;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public void place(int quantity) {
        System.out.println("  OrderService.place " + quantity);
    }

    public void cancel(String id) {
        System.out.println("  OrderService.cancel " + id);
    }
}
