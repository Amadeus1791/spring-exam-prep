package com.example.shop.ch2_2.questions.q6_extractor;

import java.util.Map;
import java.util.TreeMap;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;

/**
 * Chapter 2.2, exam question 6.
 * Slide: "A6": a sketch of the extractor that builds the map.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        // once for all rows: you call next(), you build one result
        ResultSetExtractor<Map<String, Integer>> perBrand = resultSet -> {
            Map<String, Integer> counts = new TreeMap<>();
            while (resultSet.next()) {
                String brand = resultSet.getString("brand");
                counts.put(brand, counts.getOrDefault(brand, 0) + 1);
            }
            return counts;
        };
        Map<String, Integer> counts = jdbcTemplate.query("SELECT brand FROM product", perBrand);
        System.out.println(counts);
        context.close();
    }
}
