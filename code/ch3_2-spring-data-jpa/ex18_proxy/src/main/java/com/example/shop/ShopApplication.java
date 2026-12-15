package com.example.shop;

import java.lang.reflect.Proxy;

import org.springframework.aop.framework.Advised;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) throws Exception {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        ProductRepository products = context.getBean(ProductRepository.class);
        System.out.println("proxy:  " + Proxy.isProxyClass(products.getClass()));
        Object target = ((Advised) products).getTargetSource().getTarget();
        System.out.println("target: " + target.getClass().getName());
        context.close();
    }
}
