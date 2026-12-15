package com.example.shop.ch2_2.questions.q5_inlist;

import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

/**
 * Chapter 2.2, exam question 5.
 * Slide: "Q5".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        NamedParameterJdbcTemplate named = context.getBean(NamedParameterJdbcTemplate.class);
        List<Integer> ids = List.of(2, 3);
        try {
            List<String> a = named.queryForList("SELECT name FROM product WHERE id IN (:ids) ORDER BY id",
                    Map.of("ids", ids), String.class);
            System.out.println(a);
            List<String> b = jdbcTemplate.queryForList("SELECT name FROM product WHERE id IN (?) ORDER BY id",
                    String.class, ids);
            System.out.println(b);
        } catch (DataAccessException e) {
            System.out.println(e.getClass().getSimpleName());
        }
        context.close();
    }
}
