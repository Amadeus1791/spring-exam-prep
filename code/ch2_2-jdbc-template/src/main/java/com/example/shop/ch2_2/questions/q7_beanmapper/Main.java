package com.example.shop.ch2_2.questions.q7_beanmapper;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, exam question 7.
 * Slide: "Q7".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        ProductBean p = jdbcTemplate.queryForObject("SELECT id, name, brand, price FROM product WHERE id = 2",
                new BeanPropertyRowMapper<>(ProductBean.class));
        System.out.println(p.getName() + " " + p.getUnitPrice() + " " + p.getNote());
        context.close();
    }
}
