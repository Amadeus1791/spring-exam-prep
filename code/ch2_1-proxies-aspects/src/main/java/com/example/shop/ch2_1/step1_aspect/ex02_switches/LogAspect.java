package com.example.shop.ch2_1.step1_aspect.ex02_switches;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class LogAspect {

    @Before("execution(* com.example.shop.ch2_1.step1_aspect.ex02_switches.Checkout.pay(..))")
    public void log(JoinPoint joinPoint) {
        System.out.println("[log] " + joinPoint.getSignature().getName());
    }
}
