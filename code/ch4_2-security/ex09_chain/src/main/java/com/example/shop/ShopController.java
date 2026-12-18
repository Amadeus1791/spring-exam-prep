package com.example.shop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ShopController {

    @GetMapping("/products")
    public String products() {
        return "5 products";
    }

    @GetMapping("/orders")
    public String orders() {
        return "your orders";
    }

    @GetMapping("/admin/report")
    public String report() {
        return "sales report";
    }
}
