package com.example.shop.ch1_2.step1_handin.ex01_methodcall;

public class PriceService {

    private final Catalog catalog;

    public PriceService(Catalog catalog) {
        this.catalog = catalog;
    }

    public Catalog catalog() {
        return catalog;
    }
}
