package com.example.shop;

import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

// no @ConfigurationPropertiesScan, no @EnableConfigurationProperties
@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        try {
            System.out.println(context.getBean(ShopProperties.class));
        } catch (NoSuchBeanDefinitionException e) {
            System.out.println(e.getClass().getSimpleName());
            System.out.println(e.getMessage());
        }
        context.close();
    }
}
