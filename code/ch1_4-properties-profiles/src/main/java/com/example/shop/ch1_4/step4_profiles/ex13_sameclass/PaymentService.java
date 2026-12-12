package com.example.shop.ch1_4.step4_profiles.ex13_sameclass;

public class PaymentService {

    private final String kind;

    public PaymentService(String kind) {
        this.kind = kind;
    }

    public String kind() {
        return kind;
    }
}
