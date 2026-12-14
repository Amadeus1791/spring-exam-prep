package com.example.shop.ch2_1.step4_proxies.ex17_jdkproxy;

import java.util.List;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 4: Proxies.
 * Slide: "Think first: a bean with an interface".
 */
public class Main {

    public static void main(String[] args) {
        for (Class<?> config : List.of(ShopConfig.class, ClassProxyConfig.class)) {
            System.out.println("--- " + config.getSimpleName());
            var context = new AnnotationConfigApplicationContext(config);
            PaymentService payment = context.getBean(PaymentService.class);
            String name = payment.getClass().getSimpleName();
            System.out.println("class:                  " + name.replaceAll("[0-9]+$", "NN"));
            System.out.println("instanceof CardPayment: " + (payment instanceof CardPayment));
            payment.pay(20);
            try {
                context.getBean(CardPayment.class);
                System.out.println("getBean(CardPayment.class): works");
            } catch (Exception e) {
                System.out.println("getBean(CardPayment.class): " + e.getClass().getSimpleName());
            }
            context.close();
        }
    }
}
