package com.example.shop.ch1_4.questions.q2_value;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Label {

    @Value("${shop.fee}")
    private int fee;

    @Value("${shop.currency:EUR}")
    private String currency;

    @Value("shop.name")
    private String name;

    public String text() {
        return fee + " " + currency + " " + name;
    }
}
