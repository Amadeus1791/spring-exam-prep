package com.example.shop;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HookController {

    @PostMapping("/hooks/pay")
    public String hook() {
        return "hook ok";
    }

    @PostMapping("/callbacks/pay")
    public String callback() {
        return "callback ok";
    }
}
