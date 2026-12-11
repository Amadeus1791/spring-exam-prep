package com.example.shop.ch1_2.step4_optional.ex13_cycle;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, Step 4: Optional and cycles.
 * Slide: "Two beans that need each other".
 */
public class Main {

    public static void main(String[] args) {
        start("a_constructor", "Cart and Checkout need each other, by constructor:");
        start("b_setter", "Cart and Checkout need each other, by setter:");
    }

    private static void start(String sub, String label) {
        System.out.println(label);
        try {
            AnnotationConfigApplicationContext context =
                    new AnnotationConfigApplicationContext("com.example.shop.ch1_2.step4_optional.ex13_cycle." + sub);
            System.out.println("  started");
            context.close();
        } catch (RuntimeException e) {
            Throwable root = e;
            while (root.getCause() != null) {
                root = root.getCause();
            }
            System.out.println("  start fails: " + root.getClass().getSimpleName());
        }
    }
}
