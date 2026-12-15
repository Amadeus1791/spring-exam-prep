package com.example.shop;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class PageController {

    @GetMapping("/page")
    public String page() {
        return "products";
    }

    @GetMapping("/data")
    @ResponseBody
    public String data() {
        return "products";
    }
}
