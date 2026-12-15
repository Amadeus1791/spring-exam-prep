package com.example.shop.ch2_3.questions.q3_checked;

import org.springframework.stereotype.Component;

@Component
public class Gateway {

    public void charge() {
        throw new IllegalStateException("card declined");
    }
}
