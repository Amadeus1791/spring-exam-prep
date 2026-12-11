package com.example.shop.ch1_2.step4_optional.ex12_optional;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, Step 4: Optional and cycles.
 * Slides: "Overview: when there is no bean", "Way 1: a required bean" to "Way 4: ObjectProvider".
 * Every Checkout runs twice: once with a ShippingFee bean (5 EUR), once without.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Way 1, required:");
        show(RequiredCheckout.class);
        System.out.println("Way 2, required = false:");
        show(NotRequiredCheckout.class);
        System.out.println("Way 3, Optional:");
        show(OptionalCheckout.class);
        System.out.println("Way 4, ObjectProvider:");
        show(ProviderCheckout.class);
    }

    private static void show(Class<? extends Checkout> checkoutClass) {
        System.out.println("  with a fee bean: " + run(checkoutClass, true));
        System.out.println("  without:         " + run(checkoutClass, false));
    }

    private static String run(Class<? extends Checkout> checkoutClass, boolean withFee) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        if (withFee) {
            context.registerBean(FlatFee.class);
        }
        context.registerBean(checkoutClass);
        try {
            context.refresh();
        } catch (RuntimeException e) {
            Throwable root = e;
            while (root.getCause() != null) {
                root = root.getCause();
            }
            return "start fails\n    " + root.getClass().getSimpleName();
        }
        int total = context.getBean(Checkout.class).total(30);
        context.close();
        return "total(30) = " + total;
    }
}
