package com.example.shop.ch1_3.step3_birthdeath.ex10c_garbage;

import java.lang.ref.WeakReference;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 3: Birth and death.
 * Slide: "Who holds a bean: the garbage collector decides".
 * A WeakReference does not keep its object alive: get() returns null once the garbage collector has removed it.
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext("com.example.shop.ch1_3.step3_birthdeath.ex10c_garbage");
        Shop shop = context.getBean(Shop.class);
        Cart cart = context.getBean(Cart.class);
        WeakReference<Shop> shopRef = new WeakReference<>(shop);
        WeakReference<Cart> cartRef = new WeakReference<>(cart);
        shop = null;
        cart = null;
        System.gc();
        System.out.println("open:   singleton alive? " + (shopRef.get() != null));
        System.out.println("open:   prototype alive? " + (cartRef.get() != null));
        context.close();
        System.gc();
        System.out.println("closed: singleton alive? " + (shopRef.get() != null));
    }
}
