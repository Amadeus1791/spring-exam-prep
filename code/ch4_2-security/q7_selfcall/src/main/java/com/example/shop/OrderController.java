package com.example.shop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @GetMapping("/cancel/{id}")
    public String cancel(@PathVariable long id) {
        service.cancel(id);
        return "cancelled " + id;
    }

    @GetMapping("/cancel-all")
    public String cancelAll() {
        service.cancelAll();
        return "cancelled all";
    }

    @GetMapping("/count")
    public String count() {
        return service.count() + " cancelled";
    }
}
