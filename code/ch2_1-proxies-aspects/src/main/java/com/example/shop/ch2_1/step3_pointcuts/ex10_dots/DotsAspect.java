package com.example.shop.ch2_1.step3_pointcuts.ex10_dots;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DotsAspect {

    // one dot: the classes directly in the package
    @Before("execution(* com.example.shop.ch2_1.step3_pointcuts.ex10_dots.*.*(..))")
    public void oneDot() {
        System.out.println("  [shop.*.*]");
    }

    // two dots: the package and all packages below
    @Before("execution(* com.example.shop.ch2_1.step3_pointcuts.ex10_dots..*.*(..))")
    public void twoDots() {
        System.out.println("  [shop..*.*]");
    }
}
