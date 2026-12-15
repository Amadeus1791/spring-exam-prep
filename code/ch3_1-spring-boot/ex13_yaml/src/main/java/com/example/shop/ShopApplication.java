package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        Environment environment = context.getEnvironment();
        System.out.println("shop.discount = " + environment.getProperty("shop.discount"));
        System.out.println("shop.currency = " + environment.getProperty("shop.currency"));
        context.close();
    }
}
