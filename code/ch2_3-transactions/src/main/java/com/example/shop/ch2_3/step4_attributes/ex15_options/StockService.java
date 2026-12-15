package com.example.shop.ch2_3.step4_attributes.ex15_options;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
@Transactional(readOnly = true)        // the class setting
public class StockService {

    private final JdbcTemplate jdbcTemplate;

    public StockService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean find() {
        return TransactionSynchronizationManager.isCurrentTransactionReadOnly();
    }

    @Transactional                     // the method setting wins
    public boolean save() {
        return TransactionSynchronizationManager.isCurrentTransactionReadOnly();
    }

    public int clearStock() {                 // read-only, from the class, and yet it writes
        return jdbcTemplate.update("UPDATE product SET stock = 0 WHERE id = 3");
    }

    @Transactional(timeout = 1)               // seconds
    public int slowClear() throws InterruptedException {
        Thread.sleep(1500);
        return jdbcTemplate.update("UPDATE product SET stock = 0 WHERE id = 1");
    }
}
