package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        System.out.println("expressDelivery: " + context.containsBean("expressDelivery"));
        System.out.println("databaseExport:  " + context.containsBean("databaseExport"));
        System.out.println("csvExport:       " + context.containsBean("csvExport"));
        context.close();
    }
}
