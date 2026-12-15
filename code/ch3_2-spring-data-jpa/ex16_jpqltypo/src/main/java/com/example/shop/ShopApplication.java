package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        try {
            SpringApplication.run(ShopApplication.class, args);
            System.out.println("started");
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
