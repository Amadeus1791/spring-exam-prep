package com.example.shop;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

/** The five products of the shop, in memory. find returns null for an unknown id. */
@Service
public class ProductCatalog {

    private final Map<Long, Product> products = new LinkedHashMap<>();

    public ProductCatalog() {
        add(new Product(1L, "MacBook Air 13", "Apple", 1199));
        add(new Product(2L, "ThinkPad X1 Carbon", "Lenovo", 1799));
        add(new Product(3L, "LG OLED TV 55", "LG", 1299));
        add(new Product(4L, "iPad Air", "Apple", 699));
        add(new Product(5L, "Sony WH-1000XM5", "Sony", 379));
    }

    private void add(Product product) {
        products.put(product.id(), product);
    }

    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    public Product find(long id) {
        return products.get(id);
    }
}
