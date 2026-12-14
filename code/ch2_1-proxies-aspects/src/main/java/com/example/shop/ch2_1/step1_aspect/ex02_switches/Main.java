package com.example.shop.ch2_1.step1_aspect.ex02_switches;

import java.util.List;
import org.springframework.aop.support.AopUtils;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 1: The first aspect.
 * Slide: "Two switches, two silent mistakes".
 */
public class Main {

    public static void main(String[] args) {
        for (Class<?> config : List.of(BothConfig.class, NoEnableConfig.class, NoBeanConfig.class)) {
            System.out.println("--- " + config.getSimpleName());
            var context = new AnnotationConfigApplicationContext(config);
            Checkout checkout = context.getBean(Checkout.class);
            checkout.pay(20);
            System.out.println("proxy: " + AopUtils.isAopProxy(checkout));
            context.close();
        }
    }
}
