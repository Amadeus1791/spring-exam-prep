package com.example.shop.ch2_2.step1_setup.ex02_setup;

import javax.sql.DataSource;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, Step 1: DataSource and JdbcTemplate.
 * Slide: "DataSource and JdbcTemplate as beans".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        DataSource dataSource = context.getBean(DataSource.class);
        System.out.println("data source:      " + dataSource.getClass().getSimpleName());
        System.out.println("template uses it: " + (jdbcTemplate.getDataSource() == dataSource));
        // reads one value, the number of rows
        Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM product", Integer.class);
        System.out.println("products:         " + count);
        context.close();
    }
}
