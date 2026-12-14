package com.example.shop.ch1_3.step4_postprocessors.ex17b_ownpostconstruct;

import java.lang.reflect.Method;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;
import org.springframework.util.ReflectionUtils;

/**
 * Our own @PostConstruct: the core idea of CommonAnnotationBeanPostProcessor, much simplified.
 */
@Component
public class ReadyProcessor implements BeanPostProcessor {
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) {
        for (Method method : bean.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(Ready.class)) {
                System.out.println("  ReadyProcessor: calls " + method.getName() + "() of " + beanName);
                ReflectionUtils.invokeMethod(method, bean);
            }
        }
        return bean;
    }
}
