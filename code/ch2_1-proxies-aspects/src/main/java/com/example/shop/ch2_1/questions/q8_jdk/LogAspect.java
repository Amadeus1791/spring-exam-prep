package com.example.shop.ch2_1.questions.q8_jdk;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogAspect {

    @Before("execution(* com.example.shop.ch2_1.questions.q8_jdk.MailNotifier.send(..))")
    public void log() { System.out.println("[log] send"); }
}
