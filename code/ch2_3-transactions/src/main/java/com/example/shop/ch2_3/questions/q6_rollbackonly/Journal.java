package com.example.shop.ch2_3.questions.q6_rollbackonly;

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

    @Transactional
    public void writeStrict(String text) {
        throw new IllegalArgumentException("journal is full");
    }
}
