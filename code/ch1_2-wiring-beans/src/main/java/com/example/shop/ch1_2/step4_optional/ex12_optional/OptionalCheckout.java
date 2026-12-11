package com.example.shop.ch1_2.step4_optional.ex12_optional;

import java.util.Optional;

import com.example.shop.ch1_2.domain.ShippingFee;

// Way 3: without a bean, Spring hands in an empty Optional.
public class OptionalCheckout implements Checkout {

    private final Optional<ShippingFee> shippingFee;

    public OptionalCheckout(Optional<ShippingFee> shippingFee) {
        this.shippingFee = shippingFee;
    }

    @Override
    public int total(int amount) {
        if (shippingFee.isEmpty()) {
            return amount;
        }
        return amount + shippingFee.get().feeFor(amount);
    }
}
