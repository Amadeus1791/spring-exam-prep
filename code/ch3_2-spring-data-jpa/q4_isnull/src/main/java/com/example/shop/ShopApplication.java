package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        try {
            ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
            System.out.println("started");
            ProductRepository products = context.getBean(ProductRepository.class);
            products.saveAll(SampleData.products());
            try {
                System.out.println("call: " + products.findByBrandIsNull("Apple"));
            } catch (RuntimeException e) {
                System.out.println("call fails: " + e.getClass().getSimpleName());
                System.out.println(e.getMessage());
            }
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
