package com.example.shop.ch2_3.step1_switch.ex05_async;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
public class PurchaseService {

    private final JdbcTemplate jdbcTemplate;
    private final StockService stock;

    public PurchaseService(JdbcTemplate jdbcTemplate, StockService stock) {
        this.jdbcTemplate = jdbcTemplate;
        this.stock = stock;
    }

    @Transactional
    public void buy(int productId) {
        System.out.println("buy:     thread " + Thread.currentThread().getName()
                + ", transaction " + TransactionSynchronizationManager.isActualTransactionActive());
        jdbcTemplate.update("INSERT INTO payment (product_id, amount) VALUES (?, 1199)", productId);
        stock.reserve(productId);
        throw new IllegalStateException("card declined");
    }
}
