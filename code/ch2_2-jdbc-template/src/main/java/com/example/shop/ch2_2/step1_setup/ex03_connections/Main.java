package com.example.shop.ch2_2.step1_setup.ex03_connections;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, Step 1: DataSource and JdbcTemplate.
 * Slide: "Think first: three calls, how many connections?".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        CountingDataSource dataSource = context.getBean(CountingDataSource.class);
        // reads one value
        jdbcTemplate.queryForObject("SELECT COUNT(*) FROM product", Integer.class);
        // two changes
        jdbcTemplate.update("UPDATE product SET price = 1149 WHERE id = 1");
        jdbcTemplate.update("UPDATE product SET price = 1249 WHERE id = 2");
        System.out.println("three calls, getConnection(): " + dataSource.getCount());
        System.out.println("open right now:               " + dataSource.getOpen());
        context.close();
    }
}
