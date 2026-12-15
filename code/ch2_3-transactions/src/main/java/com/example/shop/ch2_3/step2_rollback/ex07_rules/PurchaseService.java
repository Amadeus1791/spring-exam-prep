package com.example.shop.ch2_3.step2_rollback.ex07_rules;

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

    // also roll back for the checked exception
    @Transactional(rollbackFor = SoldOutException.class)
    public void buyRollbackFor(int productId) throws SoldOutException {
        pay(productId);
        reserve(productId);
    }

    // commit even for an IllegalStateException
    @Transactional(noRollbackFor = IllegalStateException.class)
    public void buyNoRollbackFor(int productId) {
        pay(productId);
        throw new IllegalStateException("product " + productId + " is sold out");
    }

    // the exception never leaves the method
    @Transactional
    public void buyCaught(int productId) {
        pay(productId);
        try {
            reserve(productId);
        } catch (SoldOutException e) {
            System.out.println("         caught inside: " + e.getMessage());
        }
    }
}
