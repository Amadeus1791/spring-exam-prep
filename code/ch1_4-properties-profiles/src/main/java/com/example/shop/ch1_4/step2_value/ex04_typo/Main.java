package com.example.shop.ch1_4.step2_value.ex04_typo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, Step 2: @Value.
 * Slides: "Think first: a typo in the key", "Answer C, unless there is a placeholder configurer".
 */
public class Main {

    public static void main(String[] args) {
        start(PlainConfig.class);
        start(ResolverConfig.class);
    }

    private static void start(Class<?> config) {
        try {
            AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(config);
            System.out.println(config.getSimpleName() + ": " + context.getBean(Banner.class).text());
            context.close();
        } catch (RuntimeException e) {
            Throwable cause = e;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            System.out.println(config.getSimpleName() + ": start fails, " + cause.getClass().getSimpleName());
            System.out.println("  " + cause.getMessage());
        }
    }
}
