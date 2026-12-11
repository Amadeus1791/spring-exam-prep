package com.example.shop.ch1_2.step3_whichbean.ex10_all;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.example.shop.ch1_2.domain.ShippingFee;

@Component
public class FeeOverview {

    private final List<ShippingFee> all;
    private final Map<String, ShippingFee> byName;

    public FeeOverview(List<ShippingFee> all, Map<String, ShippingFee> byName) {
        this.all = all;
        this.byName = byName;
    }

    public void print() {
        System.out.println("List: " + all.size() + " fees");
        System.out.println("Map:  " + byName.keySet());
    }
}
