package com.example.shop.ch2_1.questions.q4_failing;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ShopAspect {

    @Before("execution(* com.example.shop.ch2_1.questions.q4_failing.Checkout.pay(..))")
    public void before() { System.out.println("B"); }
    @AfterReturning("execution(* com.example.shop.ch2_1.questions.q4_failing.Checkout.pay(..))")
    public void returned() { System.out.println("R"); }
    @After("execution(* com.example.shop.ch2_1.questions.q4_failing.Checkout.pay(..))")
    public void after() { System.out.println("A"); }
}
