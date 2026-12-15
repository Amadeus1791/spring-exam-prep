package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        // Boot: scans ShopConfig and SaleConfig
        try {
            ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
            System.out.println("Boot:  shopName = " + context.getBean("shopName"));
            context.close();
        } catch (RuntimeException e) {
            System.out.println("Boot:  " + e.getClass().getSimpleName());
        }
        // plain Spring: the same two classes
        AnnotationConfigApplicationContext plain = new AnnotationConfigApplicationContext(ShopConfig.class, SaleConfig.class);
        System.out.println("plain: shopName = " + plain.getBean("shopName"));
        plain.close();
    }
}
