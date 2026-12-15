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
        System.out.println("findByBrand(\"Apple\"):             " + products.findByBrand("Apple"));
        System.out.println("findByPriceLessThan(700):          " + products.findByPriceLessThan(700));
        System.out.println("findByBrandOrderByPriceAsc(Apple): " + products.findByBrandOrderByPriceAsc("Apple"));
        System.out.println("findFirstByOrderByPriceDesc():     " + products.findFirstByOrderByPriceDesc());
        System.out.println("countByBrand(\"Apple\"):            " + products.countByBrand("Apple"));
        System.out.println("existsByName(\"iPad Air\"):         " + products.existsByName("iPad Air"));
        System.out.println("findByNameContaining(\"Air\"):      " + products.findByNameContaining("Air"));
        context.close();
    }
}
