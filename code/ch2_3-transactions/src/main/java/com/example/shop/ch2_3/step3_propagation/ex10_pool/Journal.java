package com.example.shop.ch2_3.step3_propagation.ex10_pool;

import com.zaxxer.hikari.HikariDataSource;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class Journal {

    private final JdbcTemplate jdbcTemplate;
    private final HikariDataSource pool;

    public Journal(JdbcTemplate jdbcTemplate, HikariDataSource pool) {
        this.jdbcTemplate = jdbcTemplate;
        this.pool = pool;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void writeNew(String text) {
        jdbcTemplate.update("INSERT INTO journal (text) VALUES (?)", text);
        int active = pool.getHikariPoolMXBean().getActiveConnections();
        System.out.println("connections in use: " + active);
    }
}
