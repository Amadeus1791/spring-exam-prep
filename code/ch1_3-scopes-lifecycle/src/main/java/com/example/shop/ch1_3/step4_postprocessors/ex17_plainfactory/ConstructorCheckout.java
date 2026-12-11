package com.example.shop.ch1_3.step4_postprocessors.ex17_plainfactory;

// Constructor injection: no object without its fee.
public class ConstructorCheckout {

    private final FlatFee fee;

    public ConstructorCheckout(FlatFee fee) {
        this.fee = fee;
    }

    public FlatFee fee() {
        return fee;
    }
}
