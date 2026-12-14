package com.example.shop.ch2_1.step2_advice.ex08_allfive;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AllAspect {

    @Pointcut("execution(* com.example.shop.ch2_1.step2_advice.ex08_allfive.Checkout.pay(..))")
    public void pay() {}

    @Around("pay()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("  around, before proceed");
        try {
            return joinPoint.proceed();
        } finally {
            System.out.println("  around, after proceed");
        }
    }

    @Before("pay()")
    public void before() { System.out.println("  before"); }

    @AfterReturning("pay()")
    public void afterReturning() { System.out.println("  afterReturning"); }

    @AfterThrowing("pay()")
    public void afterThrowing() { System.out.println("  afterThrowing"); }

    @After("pay()")
    public void after() { System.out.println("  after"); }
}
