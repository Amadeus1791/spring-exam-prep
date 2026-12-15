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
        System.out.println("--- findByBrand(\"Apple\")");
        System.out.println(products.findByBrand("Apple"));
        System.out.println("--- findByPriceLessThanOrderByPriceDesc(1000)");
        System.out.println(products.findByPriceLessThanOrderByPriceDesc(1000));
        System.out.println("--- countByBrand(\"Apple\")");
        System.out.println(products.countByBrand("Apple"));
        context.close();
    }
}
