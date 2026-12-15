package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.ConfigurableEnvironment;

@SpringBootApplication
@PropertySource("classpath:shop-defaults.properties")
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        ConfigurableEnvironment environment = context.getEnvironment();
        System.out.println("shop.discount = " + environment.getProperty("shop.discount"));
        for (org.springframework.core.env.PropertySource<?> source : environment.getPropertySources()) {
            Object value = source.getProperty("shop.discount");
            String name = source.getName();
            if (name.contains(" via ")) {
                name = name.substring(0, name.indexOf(" via "));   // shorter: without the location
            }
            if (value != null) {
                System.out.println("  " + value + "  " + name);
            }
        }
        context.close();
    }
}
