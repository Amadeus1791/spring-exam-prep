package com.example.shop;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

// plain Spring: no @SpringBootApplication, no SpringApplication.run
public class ShopApplication {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(PlainConfig.class);
        System.out.println("shop.delivery-fee = " + context.getEnvironment().getProperty("shop.delivery-fee"));
        System.out.println(context.getBean(ShopProperties.class));
        context.close();
    }
}
