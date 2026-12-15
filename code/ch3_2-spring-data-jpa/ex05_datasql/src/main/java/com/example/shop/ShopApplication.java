package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        try {
            ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
            ProductRepository products = context.getBean(ProductRepository.class);
            System.out.println("products: " + products.findAll());
            context.close();
        } catch (Exception e) {
            Throwable cause = e;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            System.out.println("start fails: " + e.getClass().getSimpleName());
            System.out.println("cause:       " + cause.getClass().getSimpleName());
            System.out.println(cause.getMessage());
        }
    }
}
