package com.example.shop.ch2_1.step3_pointcuts.ex12_named;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogAspect {

    @Before("ShopPointcuts.checkout() && !ShopPointcuts.refund()")
    public void log(JoinPoint joinPoint) {
        System.out.println("[log] " + joinPoint.getSignature().getName());
    }

    @Before("ShopPointcuts.checkout() && args(total)")
    public void check(int total) {
        System.out.println("[check] total = " + total);
    }
}
