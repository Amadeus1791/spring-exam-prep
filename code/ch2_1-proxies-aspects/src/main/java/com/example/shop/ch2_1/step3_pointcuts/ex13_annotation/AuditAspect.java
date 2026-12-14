package com.example.shop.ch2_1.step3_pointcuts.ex13_annotation;

import java.util.Arrays;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditAspect {

    @Before("@annotation(com.example.shop.ch2_1.step3_pointcuts.ex13_annotation.Audited)")
    public void audit(JoinPoint joinPoint) {
        System.out.println("[audit] " + joinPoint.getSignature().toShortString()
                + " " + Arrays.toString(joinPoint.getArgs()));
    }
}
