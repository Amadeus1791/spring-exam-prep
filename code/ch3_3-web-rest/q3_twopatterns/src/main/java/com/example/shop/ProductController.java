package com.example.shop;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductCatalog catalog;

    public ProductController(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/products/{id}")
    public Product byId(@PathVariable long id) {
        return catalog.find(id);
    }

    @GetMapping("/products/{brand}")
    public List<Product> byBrand(@PathVariable String brand) {
        return catalog.findByBrand(brand);
    }
}
