package com.example.shop.ch1_4.step4_profiles.ex13_sameclass.scan;

public class TestPayment implements PaymentService {

    public String kind() {
        return "test payment (@Bean)";
    }
}
