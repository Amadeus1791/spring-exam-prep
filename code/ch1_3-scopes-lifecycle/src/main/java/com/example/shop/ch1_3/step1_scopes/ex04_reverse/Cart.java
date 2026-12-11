package com.example.shop.ch1_3.step1_scopes.ex04_reverse;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Cart {

    private static int created;

    private final int number;
    private final PriceList prices;   // a singleton

    public Cart(PriceList prices) {
        created++;
        number = created;
        this.prices = prices;
    }

    public String describe() {
        return "cart " + number + " uses price list " + prices.number();
    }
}
