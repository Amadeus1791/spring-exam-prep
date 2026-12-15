package com.example.starter;

public class PriceFormatter {

    private final String currency;

    public PriceFormatter(String currency) {
        this.currency = currency;
    }

    public String format(double amount) {
        return amount + " " + currency;
    }
}
