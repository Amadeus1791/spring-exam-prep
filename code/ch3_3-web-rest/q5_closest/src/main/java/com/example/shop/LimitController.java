package com.example.shop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LimitController {

    @GetMapping("/limits/{value}")
    public String limit(@PathVariable String value) {
        int euros = Integer.parseInt(value);
        if (euros > 1000) {
            throw new IllegalStateException("too high");
        }
        return "ok " + euros;
    }
}
