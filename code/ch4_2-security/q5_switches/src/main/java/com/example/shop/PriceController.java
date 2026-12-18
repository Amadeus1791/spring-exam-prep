package com.example.shop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PriceController {

    private final PriceService service;

    public PriceController(PriceService service) {
        this.service = service;
    }

    @GetMapping("/raise")
    public String raise() {
        return service.raise();
    }

    @GetMapping("/lower")
    public String lower() {
        return service.lower();
    }

    @GetMapping("/reset")
    public String reset() {
        return service.reset();
    }
}
