package com.example.shop;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("shop")
public class ShopProperties {

    private double deliveryFee;
    private int freeShippingFrom;
    private List<String> paymentMethods;

    public void setDeliveryFee(double deliveryFee) {
        this.deliveryFee = deliveryFee;
    }

    public void setFreeShippingFrom(int freeShippingFrom) {
        this.freeShippingFrom = freeShippingFrom;
    }

    public void setPaymentMethods(List<String> paymentMethods) {
        this.paymentMethods = paymentMethods;
    }

    @Override
    public String toString() {
        return "fee " + deliveryFee + ", free from " + freeShippingFrom + ", pay " + paymentMethods;
    }
}
