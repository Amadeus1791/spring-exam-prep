package com.example.shop;

import jakarta.servlet.Filter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.DelegatingFilterProxyRegistrationBean;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.security.web.FilterChainProxy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.filter.DelegatingFilterProxy;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        // the servlet filter Boot registers in Tomcat
        DelegatingFilterProxyRegistrationBean registration =
                context.getBean(DelegatingFilterProxyRegistrationBean.class);
        Filter inTomcat = registration.getFilter();
        System.out.println("in Tomcat: a DelegatingFilterProxy? " + (inTomcat instanceof DelegatingFilterProxy));
        // the bean it hands every request to
        Object bean = context.getBean("springSecurityFilterChain");
        System.out.println("bean:      " + bean.getClass().getSimpleName());
        FilterChainProxy proxy = (FilterChainProxy) bean;
        for (SecurityFilterChain chain : proxy.getFilterChains()) {
            System.out.println("one chain:");
            for (Filter filter : chain.getFilters()) {
                System.out.println("  " + filter.getClass().getSimpleName());
            }
        }
    }
}
