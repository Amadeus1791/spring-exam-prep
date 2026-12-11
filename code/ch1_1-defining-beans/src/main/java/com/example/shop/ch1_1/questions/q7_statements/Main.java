package com.example.shop.ch1_1.questions.q7_statements;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

/**
 * Chapter 1.1, exam question Q7.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        // E: the stereotypes carry @Component
        System.out.println("E @Service has @Component: " + Service.class.isAnnotationPresent(Component.class));
        System.out.println("E @Repository has @Component: " + Repository.class.isAnnotationPresent(Component.class));
        System.out.println("E @Controller has @Component: " + Controller.class.isAnnotationPresent(Component.class));

        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(EmptyConfig.class);
        // C: an object created with new does not become a bean, even with @Component on its class
        Coupon coupon = new Coupon();
        System.out.println("C coupons in the context: " + ctx.getBeansOfType(Coupon.class).size());
        // B: getBean does not return null
        try {
            System.out.println("B " + ctx.getBean(Coupon.class));
        } catch (RuntimeException e) {
            System.out.println("B getBean: " + e.getClass().getSimpleName());
        }
        // A: the bean of a @Bean method is named after the method, see step2_beansin/ex06_names
        // D: @ComponentScan without a package scans its own package, see step2_beansin/ex07_scan
        ctx.close();
    }
}
