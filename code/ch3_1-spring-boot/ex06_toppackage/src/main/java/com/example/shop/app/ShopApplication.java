package com.example.shop.app;

import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.shop.catalog.CatalogService;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        try {
            CatalogService catalog = context.getBean(CatalogService.class);
            System.out.println("catalog: " + catalog.count() + " products");
        } catch (NoSuchBeanDefinitionException e) {
            System.out.println(e.getClass().getSimpleName());
        }
        context.close();
    }
}
