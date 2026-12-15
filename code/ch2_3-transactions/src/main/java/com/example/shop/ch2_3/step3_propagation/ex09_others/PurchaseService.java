package com.example.shop.ch2_3.step3_propagation.ex09_others;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PurchaseService {

    private final JdbcTemplate jdbcTemplate;
    private final Journal journal;

    public PurchaseService(JdbcTemplate jdbcTemplate, Journal journal) {
        this.jdbcTemplate = jdbcTemplate;
        this.journal = journal;
    }

    // pays the price of the product
    void pay(int productId) {
        int price = jdbcTemplate.queryForObject("SELECT price FROM product WHERE id = ?",
                Integer.class, productId);
        jdbcTemplate.update("INSERT INTO payment (product_id, amount) VALUES (?, ?)",
                productId, price);
    }

    // takes one item from the stock, throws if there is none
    void reserve(int productId) {
        int stock = jdbcTemplate.queryForObject("SELECT stock FROM product WHERE id = ?",
                Integer.class, productId);
        if (stock == 0) {
            throw new IllegalStateException("product " + productId + " is sold out");
        }
        jdbcTemplate.update("UPDATE product SET stock = stock - 1 WHERE id = ?", productId);
    }

    @Transactional
    public void buySupports(int productId) {
        pay(productId);
        journal.writeSupports("attempt " + productId);
        reserve(productId);
    }

    @Transactional
    public void buyNotSupported(int productId) {
        pay(productId);
        journal.writeNotSupported("attempt " + productId);
        reserve(productId);
    }

    @Transactional
    public void buyNever(int productId) {
        pay(productId);
        journal.writeNever("attempt " + productId);
        reserve(productId);
    }
}
