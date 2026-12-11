package com.example.shop.ch1_4.step1_environment.ex04_missingfile;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, Step 1: The Environment.
 * Slide: "Where the file lies: classpath: or file:".
 */
public class Main {

    public static void main(String[] args) {
        start(StrictConfig.class);
        start(LenientConfig.class);
    }

    private static void start(Class<?> config) {
        try {
            AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(config);
            System.out.println(config.getSimpleName() + ": started");
            context.close();
        } catch (RuntimeException e) {
            Throwable cause = e;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            System.out.println(config.getSimpleName() + ": start fails, " + cause.getClass().getSimpleName());
        }
    }
}
