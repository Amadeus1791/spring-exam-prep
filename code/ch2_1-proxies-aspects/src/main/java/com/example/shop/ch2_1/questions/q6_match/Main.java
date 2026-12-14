package com.example.shop.ch2_1.questions.q6_match;

import com.example.shop.ch2_1.questions.q6_match.repo.ProductService;
import com.example.shop.ch2_1.questions.q6_match.service.CheckoutService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, exam question Q6.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        CheckoutService checkout = context.getBean(CheckoutService.class);
        System.out.println("1"); checkout.findReceipt("r1");
        System.out.println("2"); checkout.findReceipt("r1", 2026);
        System.out.println("3"); checkout.findAll();
        System.out.println("4"); context.getBean(ProductService.class).findByName("ThinkPad");
        context.close();
    }
}
