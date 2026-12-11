package com.example.shop.ch1_1.step1_start.ex02_refresh;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.1, Step 1: Start a container.
 * Slide: "What refresh() and close() do".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        System.out.println("register");
        context.register(FeedConfig.class);
        System.out.println("refresh");
        context.refresh();
        System.out.println("getBean");
        context.getBean(StockFeed.class);
        System.out.println("close");
        context.close();
        System.out.println("end");
    }
}
