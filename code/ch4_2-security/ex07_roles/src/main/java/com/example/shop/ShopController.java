package com.example.shop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ShopController {

    @GetMapping("/by-role")
    public String byRole() {
        return "ok";
    }

    @GetMapping("/by-authority")
    public String byAuthority() {
        return "ok";
    }

    @GetMapping("/by-full")
    public String byFull() {
        return "ok";
    }
}
