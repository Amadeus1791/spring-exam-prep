package com.example.shop;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CartController {

    @PostMapping("/cart/{id}")
    public String add(@PathVariable long id) {
        if (id == 3) {
            throw new OutOfStockException(id);
        }
        return "in the cart: " + id;
    }
}
