package com.example.shop.ch1_4.step1_environment.ex02_environment;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.PropertySource;

/**
 * Chapter 1.4, Step 1: The Environment.
 * Slides: "The Environment of a container", "Reading values: the getProperty family".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        ConfigurableEnvironment env = context.getEnvironment();
        System.out.println(env.getClass().getSimpleName() + ", sources in this order:");
        for (PropertySource<?> source : env.getPropertySources()) {
            System.out.println("  " + source.getName());
        }
        System.out.println("shop.name:              " + env.getProperty("shop.name"));
        System.out.println("shop.fee * 2:           " + env.getProperty("shop.fee", Integer.class) * 2);
        System.out.println("shop.currency:          " + env.getProperty("shop.currency"));
        System.out.println("shop.currency, default: " + env.getProperty("shop.currency", "EUR"));
        try {
            env.getRequiredProperty("shop.currency");
        } catch (IllegalStateException e) {
            System.out.println("getRequiredProperty:    " + e.getClass().getSimpleName());
            System.out.println("  " + e.getMessage());
        }
        context.close();
    }
}
