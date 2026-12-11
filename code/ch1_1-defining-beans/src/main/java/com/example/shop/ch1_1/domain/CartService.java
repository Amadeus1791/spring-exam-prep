package com.example.shop.ch1_1.domain;

public class CartService {

    private final ProductCatalog catalog;
    private final ShippingFee shippingFee;
    private int sum;

    public CartService(ProductCatalog catalog, ShippingFee shippingFee) {
        this.catalog = catalog;
        this.shippingFee = shippingFee;
    }

    public void add(String product) {
        sum = sum + catalog.priceOf(product);
    }

    public int total() {
        return sum + shippingFee.feeFor(sum);
    }
}
