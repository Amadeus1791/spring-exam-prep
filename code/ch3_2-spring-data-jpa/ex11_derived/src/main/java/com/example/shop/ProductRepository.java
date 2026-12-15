package com.example.shop;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByBrand(String brand);

    List<Product> findByPriceLessThan(int maxPrice);

    List<Product> findByBrandOrderByPriceAsc(String brand);

    Product findFirstByOrderByPriceDesc();

    long countByBrand(String brand);

    boolean existsByName(String name);

    List<Product> findByNameContaining(String part);
}
