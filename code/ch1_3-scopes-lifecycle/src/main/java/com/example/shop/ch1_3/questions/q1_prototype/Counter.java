package com.example.shop.ch1_3.questions.q1_prototype;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Counter {

    private int count;

    public int next() {
        count++;
        return count;
    }
}
