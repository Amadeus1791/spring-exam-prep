package com.example.shop.ch2_1.step4_proxies.ex18_self;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogAspect {

    @Before("execution(* com.example.shop.ch2_1.step4_proxies.ex18_self.Checkout.pay(..))")
    public void log(JoinPoint joinPoint) {
        System.out.println("[log] " + joinPoint.getSignature().getName());
    }
}
