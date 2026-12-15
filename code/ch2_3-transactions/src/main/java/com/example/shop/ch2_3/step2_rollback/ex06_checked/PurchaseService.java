package com.example.shop.ch2_3.step2_rollback.ex06_checked;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PurchaseService {

    private final JdbcTemplate jdbcTemplate;

    public PurchaseService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // pays the price of the product
    void pay(int productId) {
        int price = jdbcTemplate.queryForObject("SELECT price FROM product WHERE id = ?",
                Integer.class, productId);
        jdbcTemplate.update("INSERT INTO payment (product_id, amount) VALUES (?, ?)",
                productId, price);
    }

    // takes one item from the stock, throws a checked exception if there is none
    void reserve(int productId) throws SoldOutException {
        int stock = jdbcTemplate.queryForObject("SELECT stock FROM product WHERE id = ?",
                Integer.class, productId);
        if (stock == 0) {
            throw new SoldOutException("product " + productId + " is sold out");
        }
        jdbcTemplate.update("UPDATE product SET stock = stock - 1 WHERE id = ?", productId);
    }

    @Transactional
    public void buy(int productId) throws SoldOutException {
        pay(productId);
        reserve(productId);
    }
}
