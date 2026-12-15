package com.example.shop;

public class Offer {

    private String name = "iPad Air";
    private int price = 699;
    public String brand = "Apple";

    public String getName() { return name; }
    public boolean isOnSale() { return true; }
    public int discount() { return 10; }
}
