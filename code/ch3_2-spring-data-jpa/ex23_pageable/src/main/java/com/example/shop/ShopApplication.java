package com.example.shop;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        ProductRepository products = context.getBean(ProductRepository.class);
        products.saveAll(SampleData.products());
        System.out.println("--- page 0");
        Page<Product> first = products.findByPriceLessThan(1500, PageRequest.of(0, 2, Sort.by("price")));
        System.out.println(first.getContent() + ", pages: " + first.getTotalPages());
        System.out.println("--- page 1");
        Page<Product> second = products.findByPriceLessThan(1500, PageRequest.of(1, 2, Sort.by("price")));
        System.out.println(second.getContent() + ", pages: " + second.getTotalPages());
        context.close();
    }
}
