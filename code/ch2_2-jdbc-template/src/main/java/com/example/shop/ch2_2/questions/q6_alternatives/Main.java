package com.example.shop.ch2_2.questions.q6_alternatives;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.jdbc.core.RowMapper;

/**
 * Chapter 2.2, exam question 6.
 * The same map without a ResultSetExtractor: possible, but with a detour.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        // RowMapper: first a list with one brand per row, then your own loop
        RowMapper<String> brandMapper = (resultSet, rowNumber) -> resultSet.getString("brand");
        List<String> brands = jdbcTemplate.query("SELECT brand FROM product", brandMapper);
        Map<String, Integer> fromMapper = new TreeMap<>();
        for (String brand : brands) {
            fromMapper.put(brand, fromMapper.getOrDefault(brand, 0) + 1);
        }
        System.out.println("RowMapper + loop:    " + fromMapper);

        // RowCallbackHandler: returns nothing, it fills a map that lives outside
        Map<String, Integer> fromHandler = new TreeMap<>();
        RowCallbackHandler counter = resultSet -> {
            String brand = resultSet.getString("brand");
            fromHandler.put(brand, fromHandler.getOrDefault(brand, 0) + 1);
        };
        jdbcTemplate.query("SELECT brand FROM product", counter);
        System.out.println("RowCallbackHandler:  " + fromHandler);
        context.close();
    }
}
