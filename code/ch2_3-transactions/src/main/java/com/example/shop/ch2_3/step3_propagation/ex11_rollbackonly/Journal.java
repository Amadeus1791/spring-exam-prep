package com.example.shop.ch2_3.step3_propagation.ex11_rollbackonly;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class Journal {

    private final JdbcTemplate jdbcTemplate;

    public Journal(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional   // REQUIRED: joins the purchase
    public void writeStrict(String text) {
        throw new IllegalArgumentException("journal is full");
    }
}
