package com.example.shop;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Product findByBrand(String brand);

    Optional<Product> readByBrand(String brand);
}
