package com.example.shop.ch2_3.questions.q3_checked;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

    private final JdbcTemplate jdbcTemplate;
    private final Gateway gateway;

    public PaymentService(JdbcTemplate jdbcTemplate, Gateway gateway) {
        this.jdbcTemplate = jdbcTemplate;
        this.gateway = gateway;
    }

    @Transactional
    public void pay() throws PaymentException {
        jdbcTemplate.update("INSERT INTO payment (product_id, amount) VALUES (1, 1199)");
        try {
            gateway.charge();
        } catch (IllegalStateException e) {
            throw new PaymentException(e);
        }
    }
}
