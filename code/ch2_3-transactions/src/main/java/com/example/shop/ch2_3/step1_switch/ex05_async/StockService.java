package com.example.shop.ch2_3.step1_switch.ex05_async;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
public class StockService {

    private final JdbcTemplate jdbcTemplate;

    public StockService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // runs in a thread of the executor, not in the thread of the caller
    @Async
    public void reserve(int productId) {
        System.out.println("reserve: thread " + Thread.currentThread().getName()
                + ", transaction " + TransactionSynchronizationManager.isActualTransactionActive());
        jdbcTemplate.update("UPDATE product SET stock = stock - 1 WHERE id = ?", productId);
    }
}
