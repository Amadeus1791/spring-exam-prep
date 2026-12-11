package com.example.shop.ch1_3.step2_creation.ex07_dependson;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 2: Creation.
 * Slides: "A hidden dependency, and @DependsOn", "Better: make the dependency a parameter".
 */
public class Main {

    public static void main(String[] args) {
        show(HiddenConfig.class);
        show(DependsOnConfig.class);
        show(InjectedConfig.class);
    }

    private static void show(Class<?> config) {
        PriceTable.PRICES.clear();
        System.out.println(config.getSimpleName() + ":");
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(config);
        context.close();
    }
}
