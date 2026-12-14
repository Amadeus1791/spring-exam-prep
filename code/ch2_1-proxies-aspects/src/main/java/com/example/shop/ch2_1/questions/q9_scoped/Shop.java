package com.example.shop.ch2_1.questions.q9_scoped;

import org.springframework.stereotype.Service;

@Service
public class Shop {

    private final Counter counter;

    public Shop(Counter counter) {
        this.counter = counter;
    }

    public int visit() {
        return counter.next();
    }
}
