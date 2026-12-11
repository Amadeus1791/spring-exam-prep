package com.example.shop.ch1_4.step2_value.ex06_lists;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, Step 2: @Value.
 * Slide: "Lists from one line".
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("ShopConfig:");
        AnnotationConfigApplicationContext first = new AnnotationConfigApplicationContext(ShopConfig.class);
        first.getBean(Brands.class).print();
        first.close();
        System.out.println("ConversionConfig:");
        AnnotationConfigApplicationContext second = new AnnotationConfigApplicationContext(ConversionConfig.class);
        second.getBean(Brands.class).print();
        second.close();
    }
}
