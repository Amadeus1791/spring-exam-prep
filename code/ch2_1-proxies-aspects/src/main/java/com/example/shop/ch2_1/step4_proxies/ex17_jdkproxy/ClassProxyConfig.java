package com.example.shop.ch2_1.step4_proxies.ex17_jdkproxy;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@EnableAspectJAutoProxy(proxyTargetClass = true)
public class ClassProxyConfig {
    @Bean public CardPayment cardPayment() { return new CardPayment(); }
    @Bean public LogAspect logAspect() { return new LogAspect(); }
}
