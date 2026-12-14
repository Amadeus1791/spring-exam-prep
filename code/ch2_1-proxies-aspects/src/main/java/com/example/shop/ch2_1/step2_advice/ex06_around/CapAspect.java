package com.example.shop.ch2_1.step2_advice.ex06_around;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class CapAspect {

    @Around("execution(* com.example.shop.ch2_1.step2_advice.ex06_around.Checkout.pay(..))")
    public Object cap(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        if ((int) args[0] > 1000) {
            args[0] = 1000;
        }
        Object result = joinPoint.proceed(args);
        return result + " (capped)";
    }
}
