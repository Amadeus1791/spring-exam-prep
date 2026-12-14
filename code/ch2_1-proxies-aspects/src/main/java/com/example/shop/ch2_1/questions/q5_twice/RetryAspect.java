package com.example.shop.ch2_1.questions.q5_twice;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class RetryAspect {

    @Around("execution(* com.example.shop.ch2_1.questions.q5_twice.Stock.take(..))")
    public Object retry(ProceedingJoinPoint joinPoint) throws Throwable {
        joinPoint.proceed();
        return joinPoint.proceed();
    }
}
