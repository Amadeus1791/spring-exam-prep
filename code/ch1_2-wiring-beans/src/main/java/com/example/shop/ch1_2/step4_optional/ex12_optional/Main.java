package com.example.shop.ch1_2.step4_optional.ex12_optional;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, Step 4: Optional and cycles.
 * Slide: "Three ways to say "if there is one"".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.registerBean(Checkout.class);
        context.refresh();
        context.getBean(Checkout.class).print();
        context.close();

        try {
            new AnnotationConfigApplicationContext("com.example.shop.ch1_2.step4_optional.ex12_optional.required");
        } catch (RuntimeException e) {
            Throwable root = e;
            while (root.getCause() != null) {
                root = root.getCause();
            }
            System.out.println("Required, no bean: " + root.getClass().getSimpleName());
        }
    }
}
