package com.example.shop.ch2_1.step2_advice.ex05_after;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class CleanupAspect {

    @After("execution(* com.example.shop.ch2_1.step2_advice.ex05_after.Checkout.pay(..))")
    public void done(JoinPoint joinPoint) {
        System.out.println("[after] pay " + joinPoint.getArgs()[0]);
    }
}
