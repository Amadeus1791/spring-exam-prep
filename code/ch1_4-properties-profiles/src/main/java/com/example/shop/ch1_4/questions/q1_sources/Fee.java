package com.example.shop.ch1_4.questions.q1_sources;

import org.springframework.beans.factory.annotation.Value;

public class Fee {

    @Value("${shop.fee:3}")
    private int amount;

    public int amount() {
        return amount;
    }
}
