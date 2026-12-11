package com.example.shop.ch1_2.step2_constructor.ex04_constructors;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, Step 2: Which constructor?.
 * Slides: "Three classes, three results", "Q3".
 */
public class Main {

    public static void main(String[] args) {
        start("a_noargtoo", "A no-arg and one with a parameter:");
        start("b_twowithargs", "B two with parameters:");
        start("c_autowiredone", "C one with @Autowired:");
    }

    private static void start(String sub, String label) {
        System.out.println(label);
        try {
            AnnotationConfigApplicationContext context =
                    new AnnotationConfigApplicationContext("com.example.shop.ch1_2.step2_constructor.ex04_constructors." + sub);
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
