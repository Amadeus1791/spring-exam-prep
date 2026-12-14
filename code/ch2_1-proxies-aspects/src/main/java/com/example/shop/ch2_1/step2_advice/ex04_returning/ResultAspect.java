package com.example.shop.ch2_1.step2_advice.ex04_returning;

import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ResultAspect {

    @AfterReturning(pointcut = "execution(* com.example.shop.ch2_1.step2_advice.ex04_returning.Checkout.pay(..))", returning = "receipt")
    public void ok(String receipt) {
        System.out.println("[ok] " + receipt);
    }

    @AfterThrowing(pointcut = "execution(* com.example.shop.ch2_1.step2_advice.ex04_returning.Checkout.pay(..))", throwing = "ex")
    public void failed(IllegalArgumentException ex) {
        System.out.println("[failed] " + ex.getMessage());
    }
}
