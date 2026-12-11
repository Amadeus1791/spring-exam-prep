package com.example.shop.ch1_1.step2_beansin.ex09_registerbean;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.shop.ch1_1.domain.FlatShipping;
import com.example.shop.ch1_1.domain.ProductCatalog;
import com.example.shop.ch1_1.domain.ShippingFee;

/**
 * Chapter 1.1, Step 2: Put beans in.
 * Slide: "Way 3: registerBean".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.registerBean(ProductCatalog.class);
        context.registerBean("standardShipping", FlatShipping.class);
        context.refresh();

        System.out.println(context.containsBean("productCatalog"));
        System.out.println(context.getBean("standardShipping", ShippingFee.class).feeFor(20));
        context.close();
    }
}
