package com.example.shop;

public class PriceCalculator {

    public int withDiscount(int price, int percent) {
        return price - price * percent / 100;
    }
}
