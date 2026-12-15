package com.example.shop;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductCatalog catalog;

    public ProductController(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/products/{id}")
    public Product one(@PathVariable long id) {
        return catalog.find(id);
    }

    @GetMapping("/products")
    public List<Product> byBrand(@RequestParam String brand) {
        return catalog.findByBrand(brand);
    }

    @PostMapping("/products")
    public Product add(@RequestBody Product product) {
        return catalog.add(product);
    }
}
