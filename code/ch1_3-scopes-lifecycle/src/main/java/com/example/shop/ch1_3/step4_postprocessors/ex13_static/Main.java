package com.example.shop.ch1_3.step4_postprocessors.ex13_static;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 4: Post processors.
 * Slide: "A BFPP from a @Bean method: make it static".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext first = new AnnotationConfigApplicationContext(PriceService.class, NonStaticConfig.class);
        System.out.println("non-static: " + first.getBean(NonStaticConfig.class).describe());
        AnnotationConfigApplicationContext second = new AnnotationConfigApplicationContext(PriceService.class, StaticConfig.class);
        System.out.println("static:     " + second.getBean(StaticConfig.class).describe());
        first.close();
        second.close();
    }
}
