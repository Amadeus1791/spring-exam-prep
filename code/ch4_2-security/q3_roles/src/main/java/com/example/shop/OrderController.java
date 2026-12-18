package com.example.shop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @GetMapping("/orders")
    public String orders() {
        return "orders";
    }

    @GetMapping("/orders/export")
    public String export() {
        return "export";
    }
}
