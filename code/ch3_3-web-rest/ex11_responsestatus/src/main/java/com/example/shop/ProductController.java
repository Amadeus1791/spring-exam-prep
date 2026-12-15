package com.example.shop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductCatalog catalog;

    public ProductController(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/products/{id}")
    public Product one(@PathVariable long id) {
        Product product = catalog.find(id);
        if (product == null) {
            throw new ProductNotFoundException();
        }
        return product;
    }

    @PostMapping("/orders/{id}")
    public String order(@PathVariable long id) {
        throw new OutOfStockException();
    }
}
