package com.example.shop.ch1_1.step4_split.ex12_import;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.shop.ch1_1.domain.PaymentGateway;

/**
 * Chapter 1.1, Step 4: Split the config.
 * Slide: "The three ways in code".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext shopOnly = new AnnotationConfigApplicationContext(ShopConfig.class);
        try {
            shopOnly.getBean(PaymentGateway.class);
        } catch (RuntimeException e) {
            System.out.println("ShopConfig only: " + e.getClass().getSimpleName());
        }
        shopOnly.close();

        AnnotationConfigApplicationContext both = new AnnotationConfigApplicationContext(ShopConfig.class, PaymentConfig.class);
        System.out.println("Two classes: " + both.getBean(PaymentGateway.class).provider());
        both.close();

        AnnotationConfigApplicationContext imported = new AnnotationConfigApplicationContext(AppConfig.class);
        System.out.println("@Import: " + imported.getBean(PaymentGateway.class).provider());
        imported.close();

        AnnotationConfigApplicationContext scanned = new AnnotationConfigApplicationContext("com.example.shop.ch1_1.step4_split.ex12_import");
        System.out.println("Scan: " + scanned.getBean(PaymentGateway.class).provider());
        scanned.close();
    }
}
