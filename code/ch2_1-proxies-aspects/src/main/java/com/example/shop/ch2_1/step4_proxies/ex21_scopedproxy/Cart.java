package com.example.shop.ch2_1.step4_proxies.ex21_scopedproxy;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

@Component
@Scope(value = "prototype", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class Cart {

    private static int created;

    private final int number;

    public Cart() {
        created++;
        number = created;
    }

    public void add(String item) {
        System.out.println("cart " + number + ": add " + item);
    }
}
