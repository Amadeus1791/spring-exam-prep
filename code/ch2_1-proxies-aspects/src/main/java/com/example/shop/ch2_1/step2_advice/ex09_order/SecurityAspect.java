package com.example.shop.ch2_1.step2_advice.ex09_order;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class SecurityAspect {

    @Around("execution(* com.example.shop.ch2_1.step2_advice.ex09_order.Checkout.pay(..))")
    public Object wrap(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("[security] before");
        Object result = joinPoint.proceed();
        System.out.println("[security] after");
        return result;
    }
}
