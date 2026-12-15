package com.example.shop;

public class OutOfStockException
        extends RuntimeException {

    public OutOfStockException(long id) {
        super("out of stock: " + id);
    }
}
