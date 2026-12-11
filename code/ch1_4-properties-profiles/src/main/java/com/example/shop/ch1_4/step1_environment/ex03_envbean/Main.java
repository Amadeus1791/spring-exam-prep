package com.example.shop.ch1_4.step1_environment.ex03_envbean;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.Environment;

/**
 * Chapter 1.4, Step 1: The Environment.
 * Slide: "The Environment as a bean".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        SettingsPage page = context.getBean(SettingsPage.class);
        System.out.println(page.show("shop.name"));
        System.out.println(page.show("shop.fee"));
        System.out.println("the same Environment: " + (context.getBean(Environment.class) == context.getEnvironment()));
        context.close();
    }
}
