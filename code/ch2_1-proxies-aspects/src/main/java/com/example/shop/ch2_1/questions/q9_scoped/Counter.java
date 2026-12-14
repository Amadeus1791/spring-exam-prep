package com.example.shop.ch2_1.questions.q9_scoped;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

@Component
@Scope(value = "prototype", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class Counter {

    private int count;

    public int next() {
        count++;
        return count;
    }
}
