package com.example.shop.ch1_2.step4_optional.ex12_optional;

import org.springframework.beans.factory.ObjectProvider;

import com.example.shop.ch1_2.domain.ShippingFee;

// Way 4: the provider asks the container only when total() runs.
public class ProviderCheckout implements Checkout {

    private final ObjectProvider<ShippingFee> provider;

    public ProviderCheckout(
            ObjectProvider<ShippingFee> provider) {
        this.provider = provider;
    }

    @Override
    public int total(int amount) {
        ShippingFee shippingFee = provider.getIfAvailable();
        if (shippingFee == null) {
            return amount;
        }
        return amount + shippingFee.feeFor(amount);
    }
}
