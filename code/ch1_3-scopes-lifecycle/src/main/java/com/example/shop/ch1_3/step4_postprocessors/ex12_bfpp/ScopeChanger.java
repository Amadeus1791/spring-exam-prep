package com.example.shop.ch1_3.step4_postprocessors.ex12_bfpp;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.stereotype.Component;

// Runs before any bean exists. It changes a recipe, not an object.
@Component
public class ScopeChanger implements BeanFactoryPostProcessor {

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) {
        BeanDefinition recipe = beanFactory.getBeanDefinition("cart");
        System.out.println("  recipe of cart before: scope '" + recipe.getScope() + "'");
        recipe.setScope(BeanDefinition.SCOPE_PROTOTYPE);
    }
}
