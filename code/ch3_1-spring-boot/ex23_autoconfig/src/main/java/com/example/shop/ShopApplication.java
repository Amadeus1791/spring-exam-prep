package com.example.shop;

import org.springframework.beans.BeansException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.starter.PriceFormatter;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        String[] names = context.getBeanNamesForType(PriceFormatter.class);
        System.out.println("PriceFormatter beans: " + String.join(", ", names));
        try {
            System.out.println(context.getBean(PriceFormatter.class).format(4.9));
        } catch (BeansException e) {
            System.out.println(e.getClass().getSimpleName());
        }
        context.close();
    }
}
