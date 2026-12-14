package com.example.shop.ch2_1.step3_pointcuts.ex15_args;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 3: Pointcuts.
 * Slide: "args and bean: by argument, by bean name".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        OrderService orders = context.getBean(OrderService.class);
        Catalog catalog = context.getBean(Catalog.class);
        System.out.println("--- orders.place(2)");
        orders.place(2);
        System.out.println("--- orders.cancel(\"A7\")");
        orders.cancel("A7");
        System.out.println("--- catalog.restock(5)");
        catalog.restock(5);
        System.out.println("--- catalog.note(7)");
        catalog.note(7);
        System.out.println("--- catalog.note(\"x\")");
        catalog.note("x");
        context.close();
    }
}
