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
        System.out.println("findTop2ByOrderByPriceDesc(): " + products.findTop2ByOrderByPriceDesc());
        System.out.println("existsByBrandIgnoreCase(lg):  " + products.existsByBrandIgnoreCase("lg"));
        System.out.println("countByNameStartingWith(i):   " + products.countByNameStartingWith("i"));
        context.close();
    }
}
