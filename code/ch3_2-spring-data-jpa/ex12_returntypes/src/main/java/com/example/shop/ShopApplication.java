package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        ProductRepository products = context.getBean(ProductRepository.class);
        products.saveAll(SampleData.products());
        System.out.println("findByBrand(\"Sony\"):    " + products.findByBrand("Sony"));
        System.out.println("findByBrand(\"Samsung\"): " + products.findByBrand("Samsung"));
        System.out.println("readByBrand(\"Samsung\"): " + products.readByBrand("Samsung"));
        try {
            products.findByBrand("Apple");
        } catch (RuntimeException e) {
            System.out.println("findByBrand(\"Apple\"):   " + e.getClass().getSimpleName());
        }
        try {
            products.readByBrand("Apple");
        } catch (RuntimeException e) {
            System.out.println("readByBrand(\"Apple\"):   " + e.getClass().getSimpleName());
        }
        context.close();
    }
}
