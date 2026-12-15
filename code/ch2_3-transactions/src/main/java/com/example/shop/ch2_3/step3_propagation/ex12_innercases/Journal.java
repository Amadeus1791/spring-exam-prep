package com.example.shop.ch2_3.step3_propagation.ex12_innercases;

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

    @Transactional   // REQUIRED: joins
    public void failRequired(String text) {
        jdbcTemplate.update("INSERT INTO journal (text) VALUES (?)", text);
        throw new IllegalStateException("journal failed");
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void failNew(String text) {
        jdbcTemplate.update("INSERT INTO journal (text) VALUES (?)", text);
        throw new IllegalStateException("journal failed");
    }

    @Transactional(propagation = Propagation.NESTED)
    public void failNested(String text) {
        jdbcTemplate.update("INSERT INTO journal (text) VALUES (?)", text);
        throw new IllegalStateException("journal failed");
    }

    @Transactional(noRollbackFor = IllegalStateException.class)   // REQUIRED: joins
    public void failNoRollback(String text) {
        jdbcTemplate.update("INSERT INTO journal (text) VALUES (?)", text);
        throw new IllegalStateException("journal failed");
    }
}
