package com.example.shop.ch2_2.questions.q8_null;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

/**
 * Chapter 2.2, exam question 8.
 * Slide: "Q8".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        RowMapper<String> expensive = (rs, n) -> rs.getInt("price") > 1500 ? rs.getString("name") : null;
        List<String> names = jdbcTemplate.query("SELECT * FROM product ORDER BY id", expensive);
        System.out.println(names);
        context.close();
    }
}
