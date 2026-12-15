package com.example.shop;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findTop2ByOrderByPriceDesc();

    boolean existsByBrandIgnoreCase(String brand);

    long countByNameStartingWith(String prefix);
}
