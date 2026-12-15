package com.example.shop.ch2_3.step2_rollback.ex06_checked;

// A checked exception: it extends Exception, not RuntimeException
public class SoldOutException extends Exception {

    public SoldOutException(String message) {
        super(message);
    }
}
