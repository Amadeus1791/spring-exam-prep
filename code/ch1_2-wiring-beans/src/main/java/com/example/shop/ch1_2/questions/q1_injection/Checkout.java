package com.example.shop.ch1_2.questions.q1_injection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Component
public class Checkout {

    private ShippingFee a;
    private ShippingFee b;

    public void setA(ShippingFee a) {
        this.a = a;
    }

    @Autowired
    public void setB(ShippingFee b) {
        this.b = b;
    }

    public String show() {
        return (a == null) + " " + (b == null);
    }
}
