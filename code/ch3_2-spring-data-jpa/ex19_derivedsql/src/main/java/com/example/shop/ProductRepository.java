package com.example.shop;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByBrand(String brand);

    List<Product> findByPriceLessThanOrderByPriceDesc(int maxPrice);

    long countByBrand(String brand);
}
