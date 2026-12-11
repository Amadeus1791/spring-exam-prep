package com.example.shop.ch1_2.step3_whichbean.ex11_inject;

import jakarta.inject.Inject;
import jakarta.inject.Named;

import com.example.shop.ch1_2.domain.ShippingFee;

@Named
public class Checkout {

    // @Inject: like @Autowired. @Named at the injection point: like @Qualifier
    @Inject
    @Named("freeShipping")
    private ShippingFee shippingFee;

    public int total(int amount) {
        return amount + shippingFee.feeFor(amount);
    }
}
