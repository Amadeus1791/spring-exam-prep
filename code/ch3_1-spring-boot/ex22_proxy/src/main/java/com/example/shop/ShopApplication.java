package com.example.shop;

import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.plain.PlainConfig;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext boot = SpringApplication.run(ShopApplication.class, args);
        lookUp("Boot", boot);
        boot.close();
        AnnotationConfigApplicationContext plain = new AnnotationConfigApplicationContext(PlainConfig.class);
        lookUp("plain", plain);
        plain.close();
    }

    private static void lookUp(String label, ApplicationContext context) {
        System.out.println(label + ": " + context.getBean(PaymentService.class).getClass().getName());
        try {
            CardPaymentService service = context.getBean(CardPaymentService.class);
            System.out.println("  by class: " + service.pay(4.9));
        } catch (NoSuchBeanDefinitionException e) {
            System.out.println("  by class: " + e.getClass().getSimpleName());
        }
    }
}
