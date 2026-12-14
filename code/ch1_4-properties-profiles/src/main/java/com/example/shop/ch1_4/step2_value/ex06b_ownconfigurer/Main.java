package com.example.shop.ch1_4.step2_value.ex06b_ownconfigurer;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, Step 2: @Value.
 * Slide: "A placeholder configurer of your own".
 */
public class Main {

    public static void main(String[] args) {
        var good = new AnnotationConfigApplicationContext(GoodConfig.class);
        System.out.println("GoodConfig: " + good.getBean(GoodBanner.class).text());
        good.close();
        try {
            new AnnotationConfigApplicationContext(TypoConfig.class);
        } catch (RuntimeException e) {
            Throwable cause = e;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            System.out.println("TypoConfig: start fails, " + cause.getClass().getSimpleName());
            System.out.println("  " + cause.getMessage());
        }
    }
}
