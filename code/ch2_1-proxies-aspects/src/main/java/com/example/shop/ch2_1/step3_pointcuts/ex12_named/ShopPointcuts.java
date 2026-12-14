package com.example.shop.ch2_1.step3_pointcuts.ex12_named;

import org.aspectj.lang.annotation.Pointcut;

public class ShopPointcuts {

    @Pointcut("within(com.example.shop.ch2_1.step3_pointcuts.ex12_named.Checkout)")
    public void checkout() {}

    @Pointcut("execution(* refund(..))")
    public void refund() {}
}
