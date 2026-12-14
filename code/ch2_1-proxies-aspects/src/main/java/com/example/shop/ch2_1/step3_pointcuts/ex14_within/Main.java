package com.example.shop.ch2_1.step3_pointcuts.ex14_within;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.example.shop.ch2_1.step3_pointcuts.ex14_within.catalog.PriceService;
import com.example.shop.ch2_1.step3_pointcuts.ex14_within.order.OrderLog;
import com.example.shop.ch2_1.step3_pointcuts.ex14_within.order.OrderService;

/**
 * Chapter 2.1, Step 3: Pointcuts.
 * Slide: "within and @within: by package, by class annotation".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        System.out.println("--- orderService.place()");
        context.getBean(OrderService.class).place();
        System.out.println("--- orderLog.write()");
        context.getBean(OrderLog.class).write();
        System.out.println("--- priceService.price()");
        context.getBean(PriceService.class).price();
        context.close();
    }
}
