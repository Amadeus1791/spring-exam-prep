package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        ProductRepository products = context.getBean(ProductRepository.class);
        PriceService prices = context.getBean(PriceService.class);
        products.saveAll(SampleData.products());
        System.out.println("--- products.discount(\"Apple\"), no transaction");
        try {
            System.out.println("changed: " + products.discount("Apple"));
        } catch (RuntimeException e) {
            printError(e);
        }
        System.out.println("--- prices.discount(\"Apple\"), @Transactional");
        System.out.println("changed: " + prices.discount("Apple"));
        System.out.println("--- prices.discountWithoutModifying(\"Apple\"), @Transactional");
        try {
            System.out.println("changed: " + prices.discountWithoutModifying("Apple"));
        } catch (RuntimeException e) {
            printError(e);
        }
        System.out.println("--- findAll()");
        System.out.println(products.findAll());
        context.close();
    }

    private static void printError(RuntimeException e) {
        Throwable cause = e;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        System.out.println("call fails: " + e.getClass().getSimpleName());
        System.out.println("cause:      " + cause.getClass().getSimpleName());
        System.out.println(cause.getMessage());
    }
}
