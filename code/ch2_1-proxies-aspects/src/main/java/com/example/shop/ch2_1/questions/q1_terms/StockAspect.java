package com.example.shop.ch2_1.questions.q1_terms;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class StockAspect {

    @Before("execution(* com.example.shop.ch2_1.questions.q1_terms.Stock.reserve(..))")
    public void check() {
        System.out.println("[check]");
    }
}
