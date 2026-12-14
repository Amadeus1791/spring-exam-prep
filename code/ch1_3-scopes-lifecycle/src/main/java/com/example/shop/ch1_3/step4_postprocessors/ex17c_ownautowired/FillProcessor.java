package com.example.shop.ch1_3.step4_postprocessors.ex17c_ownautowired;

import java.lang.reflect.Field;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;
import org.springframework.util.ReflectionUtils;

/**
 * Our own @Autowired: the core idea of AutowiredAnnotationBeanPostProcessor, much simplified.
 */
@Component
public class FillProcessor implements BeanPostProcessor, BeanFactoryAware {
    private BeanFactory beanFactory;
    @Override
    public void setBeanFactory(BeanFactory beanFactory) {
        this.beanFactory = beanFactory;
    }
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) {
        for (Field field : bean.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(Fill.class)) {
                Object dependency = beanFactory.getBean(field.getType());
                System.out.println("  FillProcessor: fills " + beanName + "." + field.getName());
                ReflectionUtils.makeAccessible(field);
                ReflectionUtils.setField(field, bean, dependency);
            }
        }
        return bean;
    }
}
