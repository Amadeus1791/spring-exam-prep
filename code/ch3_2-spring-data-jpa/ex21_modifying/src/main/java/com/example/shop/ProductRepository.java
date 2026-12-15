package com.example.shop;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Modifying
    @Query("update Product p set p.price = p.price - 100 where p.brand = :brand")
    int discount(@Param("brand") String brand);

    @Query("update Product p set p.price = p.price - 100 where p.brand = :brand")
    int discountWithoutModifying(@Param("brand") String brand);
}
