package com.example.shop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @GetMapping("/bestseller")
    public Product bestseller() {
        return new Product(1L, "MacBook Air 13", "Apple", 1199);
    }
}
