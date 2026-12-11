package com.example.shop.ch1_4.questions.q3_spel;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Numbers {

    @Value("#{${shop.fee} * 2}")
    private int doubleFee;

    @Value("#{'${shop.name}'.length()}")
    private int nameLength;

    public String text() {
        return doubleFee + " " + nameLength;
    }
}
