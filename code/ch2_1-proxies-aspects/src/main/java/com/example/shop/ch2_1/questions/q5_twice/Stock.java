package com.example.shop.ch2_1.questions.q5_twice;

import org.springframework.stereotype.Component;

@Component
public class Stock {

    private int count = 10;

    public int take(int n) {
        count = count - n;
        return count;
    }
}
