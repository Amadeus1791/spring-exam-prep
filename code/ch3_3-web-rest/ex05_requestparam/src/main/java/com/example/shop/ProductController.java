package com.example.shop;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductCatalog catalog;

    public ProductController(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/products")
    public List<Product> byBrand(@RequestParam String brand) {
        return catalog.findByBrand(brand);
    }

    @GetMapping("/offers")
    public List<Product> offers(@RequestParam(defaultValue = "1000") int maxPrice) {
        return catalog.cheaperThan(maxPrice);
    }

    @GetMapping("/search")
    public String search(@RequestParam(required = false) String brand) {
        return "brand: " + brand;
    }
}
