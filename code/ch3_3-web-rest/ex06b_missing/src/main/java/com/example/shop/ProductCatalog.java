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
        add(new Product(null, "MacBook Air 13", "Apple", 1199));
        add(new Product(null, "ThinkPad X1 Carbon", "Lenovo", 1799));
        add(new Product(null, "LG OLED TV 55", "LG", 1299));
        add(new Product(null, "iPad Air", "Apple", 699));
        add(new Product(null, "Sony WH-1000XM5", "Sony", 379));
    }

    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    public Product find(long id) {
        return products.get(id);
    }

    public List<Product> findByBrand(String brand) {
        List<Product> result = new ArrayList<>();
        for (Product product : products.values()) {
            if (product.brand().equals(brand)) {
                result.add(product);
            }
        }
        return result;
    }

    public List<Product> cheaperThan(int maxPrice) {
        List<Product> result = new ArrayList<>();
        for (Product product : products.values()) {
            if (product.price() < maxPrice) {
                result.add(product);
            }
        }
        return result;
    }

    public Product add(Product product) {
        long id = products.size() + 1;
        Product saved = new Product(id, product.name(), product.brand(), product.price());
        products.put(id, saved);
        return saved;
    }

    public Product update(long id, Product product) {
        Product saved = new Product(id, product.name(), product.brand(), product.price());
        products.put(id, saved);
        return saved;
    }

    public void delete(long id) {
        products.remove(id);
    }
}
