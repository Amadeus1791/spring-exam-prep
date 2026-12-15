package com.example.shop;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductCatalog catalog;

    public ProductController(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/products")
    public List<Product> all() {
        return catalog.findAll();
    }

    @GetMapping("/products")
    public List<Product> apple() {
        return catalog.findByBrand("Apple");
    }
}
