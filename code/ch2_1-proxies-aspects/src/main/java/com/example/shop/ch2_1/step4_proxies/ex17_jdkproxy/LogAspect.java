package com.example.shop.ch2_1.step4_proxies.ex17_jdkproxy;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class LogAspect {

    @Before("execution(* com.example.shop.ch2_1.step4_proxies.ex17_jdkproxy.CardPayment.pay(..))")
    public void log(JoinPoint joinPoint) {
        System.out.println("[log] " + joinPoint.getSignature().getName());
    }
}
