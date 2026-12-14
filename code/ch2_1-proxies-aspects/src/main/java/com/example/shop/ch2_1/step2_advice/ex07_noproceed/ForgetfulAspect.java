package com.example.shop.ch2_1.step2_advice.ex07_noproceed;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ForgetfulAspect {

    @Around("execution(* com.example.shop.ch2_1.step2_advice.ex07_noproceed.Checkout.pay(..))")
    public Object log(ProceedingJoinPoint joinPoint) {
        System.out.println("[log] pay");
        return null;
    }
}
