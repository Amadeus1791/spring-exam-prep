package com.example.shop.ch1_2.step1_handin.ex01_methodcall;

public class StockService {

    private final Catalog catalog;

    public StockService(Catalog catalog) {
        this.catalog = catalog;
    }

    public Catalog catalog() {
        return catalog;
    }
}
