package com.example.shop.ch1_4.step4_profiles.ex10_samename;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, Step 4: Profiles.
 * Slides: "Think first: one bean name, two configuration classes", "Answer B: the later definition replaces the earlier one", "Q5".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(TestConfig.class, CardConfig.class);
        System.out.println("PaymentService beans: " + context.getBeanNamesForType(PaymentService.class).length);
        System.out.println("Test, Card:  " + context.getBean(PaymentService.class).kind());
        context.close();

        AnnotationConfigApplicationContext swapped =
                new AnnotationConfigApplicationContext(CardConfig.class, TestConfig.class);
        System.out.println("Card, Test:  " + swapped.getBean(PaymentService.class).kind());
        swapped.close();

        AnnotationConfigApplicationContext strict = new AnnotationConfigApplicationContext();
        strict.setAllowBeanDefinitionOverriding(false);
        strict.register(TestConfig.class, CardConfig.class);
        try {
            strict.refresh();
        } catch (RuntimeException e) {
            System.out.println("overriding off: " + e.getClass().getSimpleName());
        }
    }
}
