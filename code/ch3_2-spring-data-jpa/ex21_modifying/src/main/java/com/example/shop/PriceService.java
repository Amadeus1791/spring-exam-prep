package com.example.shop;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PriceService {

    private final ProductRepository products;

    public PriceService(ProductRepository products) {
        this.products = products;
    }

    @Transactional
    public int discount(String brand) {
        return products.discount(brand);
    }

    @Transactional
    public int discountWithoutModifying(String brand) {
        return products.discountWithoutModifying(brand);
    }
}
