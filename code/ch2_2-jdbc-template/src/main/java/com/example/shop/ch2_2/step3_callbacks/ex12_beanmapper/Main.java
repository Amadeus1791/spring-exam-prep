package com.example.shop.ch2_2.step3_callbacks.ex12_beanmapper;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, Step 3: Callbacks.
 * Slide: "A ready-made RowMapper: BeanPropertyRowMapper".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        // column unit_price fills the property unitPrice. brand has no property, note no column
        ProductBean bean = jdbcTemplate.queryForObject(
                "SELECT id, name, brand, price AS unit_price"
                        + " FROM product WHERE id = ?",
                new BeanPropertyRowMapper<>(ProductBean.class), 3);
        System.out.println(bean);
        context.close();
    }
}
