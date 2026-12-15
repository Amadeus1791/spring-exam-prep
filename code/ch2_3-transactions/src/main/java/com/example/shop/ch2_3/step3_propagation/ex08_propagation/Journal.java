package com.example.shop.ch2_3.step3_propagation.ex08_propagation;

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

    @Transactional   // REQUIRED, the default
    public void write(String text) {
        jdbcTemplate.update("INSERT INTO journal (text) VALUES (?)", text);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void writeNew(String text) {
        jdbcTemplate.update("INSERT INTO journal (text) VALUES (?)", text);
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public void writeMandatory(String text) {
        jdbcTemplate.update("INSERT INTO journal (text) VALUES (?)", text);
    }
}
