package com.example.shop.ch1_4.step4_profiles.ex13_sameclass.scan;

import org.springframework.stereotype.Component;

@Component("paymentService")
public class CardPayment implements PaymentService {

    public String kind() {
        return "card payment (scanned)";
    }
}
