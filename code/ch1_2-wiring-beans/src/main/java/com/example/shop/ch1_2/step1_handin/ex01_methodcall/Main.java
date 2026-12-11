package com.example.shop.ch1_2.step1_handin.ex01_methodcall;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, Step 1: Hand beans in.
 * Slides: "Way 1: one @Bean method calls another", "One catalog, not three", "Only in a full @Configuration".
 */
public class Main {

    public static void main(String[] args) {
        show(FullConfig.class);
        show(LiteConfig.class);
        show(ComponentConfig.class);
    }

    private static void show(Class<?> config) {
        Catalog.reset();
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(config);
        PriceService prices = context.getBean(PriceService.class);
        StockService stock = context.getBean(StockService.class);
        Object configBean = context.getBean(config);
        System.out.println(config.getSimpleName() + ":");
        System.out.println("  catalogs created: " + Catalog.created());
        System.out.println("  shared:           " + (prices.catalog() == stock.catalog()));
        System.out.println("  config is a subclass: " + (configBean.getClass() != config));
        context.close();
    }
}
