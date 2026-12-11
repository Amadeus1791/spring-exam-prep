package com.example.shop.ch1_1.domain;

public class PaymentGateway {

    private final String provider;

    public PaymentGateway(String provider) {
        this.provider = provider;
    }

    public String provider() {
        return provider;
    }
}
