package com.example.shop.ch2_1.step3_pointcuts.ex14_within;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class WithinAspect {

    @Before("within(com.example.shop.ch2_1.step3_pointcuts.ex14_within.order..*)")
    public void inOrder() {
        System.out.println("[within order..*]");
    }

    @Before("@within(org.springframework.stereotype.Service)")
    public void onService() {
        System.out.println("[@within Service]");
    }
}
