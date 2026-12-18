package com.example.shop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.test.context.transaction.AfterTransaction;
import org.springframework.transaction.annotation.Transactional;

@SpringJUnitConfig(DbConfig.class)
@Transactional
class SaleTest {

    @Autowired JdbcTemplate jdbc;
    @Autowired AuditLog audit;

    @Test
    void sell() {
        jdbc.update(
                "insert into product values ('iPad Air', 699)");
        audit.log("sold iPad Air");
    }

    // measuring only: counts the rows after the test transaction has ended
    @AfterTransaction
    void count() {
        int products = jdbc.queryForObject("select count(*) from product", Integer.class);
        int audits = jdbc.queryForObject("select count(*) from audit", Integer.class);
        System.out.println("after the test: product " + products + ", audit " + audits);
    }
}
