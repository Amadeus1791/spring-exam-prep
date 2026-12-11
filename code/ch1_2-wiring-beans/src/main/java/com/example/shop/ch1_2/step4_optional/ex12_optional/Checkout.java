package com.example.shop.ch1_2.step4_optional.ex12_optional;

import java.util.Optional;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

// There is no ShippingFee bean in this package.
@Component
public class Checkout {

    private ShippingFee viaSetter;
    private final Optional<ShippingFee> viaOptional;
    private final ObjectProvider<ShippingFee> viaProvider;

    public Checkout(Optional<ShippingFee> viaOptional, ObjectProvider<ShippingFee> viaProvider) {
        this.viaOptional = viaOptional;
        this.viaProvider = viaProvider;
    }

    @Autowired(required = false)
    public void setShippingFee(ShippingFee shippingFee) {
        this.viaSetter = shippingFee;
    }

    public void print() {
        System.out.println("required = false: " + viaSetter);
        System.out.println("Optional:         " + viaOptional.isPresent());
        System.out.println("ObjectProvider:   " + viaProvider.getIfAvailable());
    }
}
