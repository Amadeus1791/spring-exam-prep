package com.example.shop;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CountController {

    @RequestMapping("/count")
    public String count() {
        return "5 products";
    }
}
