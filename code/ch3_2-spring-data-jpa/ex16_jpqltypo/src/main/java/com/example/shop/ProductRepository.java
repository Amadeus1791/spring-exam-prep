package com.example.shop;

import java.util.List;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("select p from Prodcut p where p.brand = ?1")
    List<Product> ofBrand(String brand);
}
