package com.example.shop.ch2_1.step4_proxies.ex16_proxy;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogAspect {

    @Around("execution(* com.example.shop.ch2_1.step4_proxies.ex16_proxy.Checkout.pay(..))")
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("[log] before " + joinPoint.getSignature().getName());
        Object result = joinPoint.proceed();
        System.out.println("[log] after " + joinPoint.getSignature().getName());
        return result;
    }
}
