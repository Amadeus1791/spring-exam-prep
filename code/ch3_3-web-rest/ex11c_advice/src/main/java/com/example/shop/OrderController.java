package com.example.shop;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @PostMapping("/orders/{id}")
    public String order(@PathVariable long id) {
        if (id == 3) {
            throw new OutOfStockException(id);
        }
        return "ordered " + id;
    }
}
