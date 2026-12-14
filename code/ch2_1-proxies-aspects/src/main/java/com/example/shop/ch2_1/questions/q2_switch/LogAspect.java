package com.example.shop.ch2_1.questions.q2_switch;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class LogAspect {

    @Before("execution(* com.example.shop.ch2_1.questions.q2_switch.Checkout.pay(..))")
    public void log() {
        System.out.println("[log] pay");
    }
}
