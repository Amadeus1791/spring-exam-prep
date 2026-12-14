package com.example.shop.ch2_1.step4_proxies.ex17_jdkproxy;
public class CardPayment implements PaymentService {

    @Override
    public String pay(int total) {
        System.out.println("CardPayment: paid " + total + " EUR");
        return "receipt " + total;
    }
}
