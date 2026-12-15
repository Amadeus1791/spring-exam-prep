package com.example.shop;

import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        DispatcherServlet servlet = context.getBean(DispatcherServlet.class);
        System.out.println("servlet bean: " + context.getBeanNamesForType(DispatcherServlet.class)[0]
                + " (" + servlet.getClass().getSimpleName() + ")");
        RequestMappingHandlerMapping mapping = context.getBean(RequestMappingHandlerMapping.class);
        System.out.println("--- handler mapping: mapping -> method");
        Set<String> lines = new TreeSet<>();    // sorted: the map has no fixed order
        for (Map.Entry<RequestMappingInfo, HandlerMethod> entry : mapping.getHandlerMethods().entrySet()) {
            HandlerMethod method = entry.getValue();
            lines.add(entry.getKey() + " -> " + method.getBeanType().getSimpleName() + "." + method.getMethod().getName());
        }
        for (String line : lines) {
            System.out.println(line);
        }
        RequestMappingHandlerAdapter adapter = context.getBean(RequestMappingHandlerAdapter.class);
        System.out.println("--- message converters, in this order");
        for (HttpMessageConverter<?> converter : adapter.getMessageConverters()) {
            System.out.println(converter.getClass().getSimpleName());
        }
        context.close();
    }
}
