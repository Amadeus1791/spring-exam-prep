package com.example.shop.ch2_2.questions.q3_keys;

import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, exam question 3.
 * Slide: "Q3".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        List<Map<String, Object>> rows = jdbcTemplate.queryForList("SELECT id, name FROM product ORDER BY id");
        Map<String, Object> first = rows.get(0);
        System.out.println(rows.size() + " " + first.get("name") + " " + first.get("NAME"));
        context.close();
    }
}
