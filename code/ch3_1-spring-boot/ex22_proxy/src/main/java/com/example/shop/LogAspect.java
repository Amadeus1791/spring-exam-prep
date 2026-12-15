package com.example.shop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogAspect {

    @Before("execution(* com.example.shop"
          + ".CardPaymentService.pay(..))")
    public void log() {
        System.out.println("  log: pay");
    }
}
