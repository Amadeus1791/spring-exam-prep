package com.example.shop.ch2_3.step3_propagation.ex09_others;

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

    @Transactional(propagation = Propagation.SUPPORTS)
    public void writeSupports(String text) {
        jdbcTemplate.update("INSERT INTO journal (text) VALUES (?)", text);
    }

    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void writeNotSupported(String text) {
        jdbcTemplate.update("INSERT INTO journal (text) VALUES (?)", text);
    }

    @Transactional(propagation = Propagation.NEVER)
    public void writeNever(String text) {
        jdbcTemplate.update("INSERT INTO journal (text) VALUES (?)", text);
    }
}
