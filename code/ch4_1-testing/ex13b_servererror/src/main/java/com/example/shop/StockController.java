package com.example.shop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StockController {

    @GetMapping("/stock")
    public int stock() {
        throw new IllegalStateException("stock service down");
    }
}
