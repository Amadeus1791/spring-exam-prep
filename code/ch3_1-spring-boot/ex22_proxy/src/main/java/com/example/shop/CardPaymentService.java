package com.example.shop;

import org.springframework.stereotype.Service;

@Service
public class CardPaymentService implements PaymentService {

    @Override
    public String pay(double amount) {
        return "paid " + amount;
    }
}
