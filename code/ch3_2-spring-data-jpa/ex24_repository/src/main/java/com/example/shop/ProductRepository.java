package com.example.shop;

import java.util.Optional;

import org.springframework.data.repository.Repository;

public interface ProductRepository extends Repository<Product, Long> {

    Optional<Product> findById(Long id);

    Product save(Product product);
}
