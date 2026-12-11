package com.example.shop.ch1_3.step3_birthdeath.ex11_inferred;

import org.springframework.stereotype.Component;

@Component
public class Display {

    public void close() {
        System.out.println("  Display: close()");
    }
}
