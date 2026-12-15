package com.example.shop;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("select p from Product p where p.price < :max order by p.price")
    List<Product> cheaperThan(@Param("max") int maxPrice);

    @Query(value = "SELECT * FROM product WHERE price > ?1", nativeQuery = true)
    List<Product> moreExpensiveThan(int minPrice);
}
