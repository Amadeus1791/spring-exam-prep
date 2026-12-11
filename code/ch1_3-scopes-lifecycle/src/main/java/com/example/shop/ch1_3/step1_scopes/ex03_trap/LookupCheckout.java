package com.example.shop.ch1_3.step1_scopes.ex03_trap;

import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Service;

// Fix 2: a @Lookup method.
@Service
public class LookupCheckout {

    // Spring overrides this method in a subclass: it returns a new Cart bean.
    @Lookup
    public Cart newCart() {
        return null;
    }
}
