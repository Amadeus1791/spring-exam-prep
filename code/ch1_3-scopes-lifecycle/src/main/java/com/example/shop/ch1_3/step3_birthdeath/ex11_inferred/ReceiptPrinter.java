package com.example.shop.ch1_3.step3_birthdeath.ex11_inferred;

import org.springframework.stereotype.Component;

@Component
public class ReceiptPrinter implements AutoCloseable {

    @Override
    public void close() {
        System.out.println("  ReceiptPrinter: close()");
    }
}
