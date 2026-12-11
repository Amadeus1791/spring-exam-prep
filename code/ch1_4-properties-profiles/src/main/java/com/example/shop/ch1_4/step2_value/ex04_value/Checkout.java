package com.example.shop.ch1_4.step2_value.ex04_value;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Checkout {

    private final String shopName;
    private final int fee;
    private final String currency;

    public Checkout(@Value("${shop.name}") String shopName,
                    @Value("${shop.fee}") int fee,
                    @Value("${shop.currency:EUR}") String currency) {
        this.shopName = shopName;
        this.fee = fee;
        this.currency = currency;
    }

    public String describe() {
        return shopName + ", fee " + fee + " " + currency;
    }
}
