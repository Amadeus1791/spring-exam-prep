package com.example.shop.ch2_2.step2_queries.ex08_named;

import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

/**
 * Chapter 2.2, Step 2: Queries and updates.
 * Slide: "Named parameters".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        NamedParameterJdbcTemplate namedTemplate = context.getBean(NamedParameterJdbcTemplate.class);

        // the values for the ?, in the order of the ?
        List<String> byPosition = jdbcTemplate.queryForList(
                "SELECT name FROM product WHERE brand = ? AND price < ?", String.class, "Apple", 1500);
        System.out.println("by position: " + byPosition);

        // the same two values, swapped
        try {
            List<String> swapped = jdbcTemplate.queryForList(
                    "SELECT name FROM product WHERE brand = ? AND price < ?", String.class, 1500, "Apple");
            System.out.println("swapped:     " + swapped);
        } catch (DataAccessException e) {
            System.out.println("swapped:     " + e.getClass().getSimpleName());
        }

        // each value has a name, the order does not matter
        var params = new MapSqlParameterSource();
        params.addValue("max", 1500);
        params.addValue("brand", "Apple");
        List<String> cheapApple = namedTemplate.queryForList(
                "SELECT name FROM product WHERE brand = :brand AND price < :max", params, String.class);
        System.out.println("by name:     " + cheapApple);

        // a list for IN: (:ids) becomes (?, ?)
        List<String> byIds = namedTemplate.queryForList(
                "SELECT name FROM product WHERE id IN (:ids) ORDER BY id",
                Map.of("ids", List.of(1, 3)), String.class);
        System.out.println("IN (:ids):   " + byIds);

        // the same list for one plain ?
        try {
            List<String> plain = jdbcTemplate.queryForList(
                    "SELECT name FROM product WHERE id IN (?) ORDER BY id", String.class, List.of(1, 3));
            System.out.println("IN (?):      " + plain);
        } catch (DataAccessException e) {
            System.out.println("IN (?):      " + e.getClass().getSimpleName());
        }

        // a name without a value
        try {
            namedTemplate.queryForList(
                    "SELECT name FROM product WHERE price < :max", Map.of("min", 1500), String.class);
        } catch (DataAccessException e) {
            System.out.println("no :max:     " + e.getClass().getSimpleName());
        }
        context.close();
    }
}
