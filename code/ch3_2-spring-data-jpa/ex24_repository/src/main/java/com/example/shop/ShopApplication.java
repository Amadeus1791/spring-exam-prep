package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        ProductRepository products = context.getBean(ProductRepository.class);
        Product saved = products.save(new Product("iPad Air", "Apple", 699));
        System.out.println("saved, id:   " + saved.getId());
        System.out.println("findById(1): " + products.findById(1L));
        context.close();
    }
}
