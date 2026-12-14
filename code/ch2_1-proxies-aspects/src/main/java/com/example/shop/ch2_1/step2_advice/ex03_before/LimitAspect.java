package com.example.shop.ch2_1.step2_advice.ex03_before;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LimitAspect {

    @Before("execution(* com.example.shop.ch2_1.step2_advice.ex03_before.Checkout.pay(..))")
    public void check(JoinPoint joinPoint) {
        int total = (int) joinPoint.getArgs()[0];
        System.out.println("[check] " + total + " EUR");
        if (total > 1000) {
            throw new IllegalStateException("over the limit: " + total);
        }
    }
}
