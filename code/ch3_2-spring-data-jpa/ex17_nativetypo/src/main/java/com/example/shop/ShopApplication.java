package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        System.out.println("started");
        ProductRepository products = context.getBean(ProductRepository.class);
        try {
            products.ofBrand("Apple");
        } catch (RuntimeException e) {
            System.out.println("call fails: " + e.getClass().getSimpleName());
        }
        context.close();
    }
}
