package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        Cart cart = context.getBean(Cart.class);
        cart.add("MacBook Air 13");
        cart.add("LG OLED TV 55");
        cart.add("ThinkPad X1 Carbon");
    }
}
