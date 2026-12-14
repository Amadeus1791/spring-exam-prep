package com.example.shop.ch2_1.questions.q6_match.service;

import org.springframework.stereotype.Component;

@Component
public class CheckoutService {
    public String findReceipt(String id) { return "receipt"; }
    public String findReceipt(String id, int year) { return "receipt"; }
    public String findAll() { return "all"; }
}
