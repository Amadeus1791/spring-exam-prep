package com.example.shop.ch2_1.step4_proxies.ex16_proxy;

import org.springframework.aop.support.AopUtils;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 4: Proxies.
 * Slide: "Who builds the proxy" and "@Configuration is a CGLIB proxy, too".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        Checkout checkout = context.getBean(Checkout.class);
        System.out.println("class:      " + checkout.getClass().getSimpleName());
        System.out.println("superclass: " + checkout.getClass().getSuperclass().getSimpleName());
        System.out.println("proxy:      " + AopUtils.isAopProxy(checkout));
        for (String name : context.getBeanDefinitionNames()) {
            if (name.contains("AutoProxy")) {
                System.out.println("built by:   " + context.getBean(name).getClass().getSimpleName());
            }
        }
        System.out.println("config:     " + context.getBean(ShopConfig.class).getClass().getSimpleName());
        System.out.println("--- from the container");
        checkout.pay(20);
        System.out.println("--- with new");
        new Checkout().pay(20);
        context.close();
    }
}
