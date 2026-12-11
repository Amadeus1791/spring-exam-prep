package com.example.shop.ch1_2.questions.q5_list;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Component
public class FeeTable {

    private final List<ShippingFee> fees;

    public FeeTable(List<ShippingFee> fees) {
        this.fees = fees;
    }

    public int count() {
        return fees.size();
    }
}
