package com.example.shop.ch2_1.step3_pointcuts.ex15_args;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ArgsAspect {

    @Before("within(com.example.shop.ch2_1.step3_pointcuts.ex15_args..*) && args(Integer)")
    public void oneInteger() {
        System.out.println("[args Integer]");
    }

    @Before("bean(*Service)")
    public void serviceBean() {
        System.out.println("[bean *Service]");
    }
}
