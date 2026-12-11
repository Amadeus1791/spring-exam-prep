package com.example.shop.ch1_3.step4_postprocessors.ex14_bpp;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 4: Post processors.
 * Slides: "BeanPostProcessor: see every bean", "BeanPostProcessor: the run".
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("start");
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.register(PriceService.class, Cart.class, Inspector.class);
        context.refresh();
        PriceService prices = context.getBean(PriceService.class);
        System.out.println("PriceService bean: " + prices.getClass().getSimpleName() + ", price " + prices.price());
        context.close();
    }
}
