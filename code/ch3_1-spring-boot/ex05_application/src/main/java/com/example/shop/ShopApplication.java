package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.shop.catalog.CatalogService;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        CatalogService catalog = context.getBean(CatalogService.class);
        System.out.println("context: " + context.getClass().getSimpleName());
        System.out.println("catalog: " + catalog.count() + " products");
        context.close();
    }
}
