package com.example.shop;

import java.util.List;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query(value = "SELECT * FROM prodcut WHERE brand = ?1", nativeQuery = true)
    List<Product> ofBrand(String brand);
}
