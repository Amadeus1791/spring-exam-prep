package com.example.shop.ch1_4.step2_value.ex06b_ownconfigurer;

import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.core.env.Environment;

/**
 * A placeholder configurer of our own: the core idea of PropertySourcesPlaceholderConfigurer, much simplified.
 */
public class StrictPlaceholders implements BeanFactoryPostProcessor {

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory factory) {
        Environment environment = factory.getBean(Environment.class);
        // from now on every ${...} in @Value goes through this resolver: an unknown key throws
        factory.addEmbeddedValueResolver(text -> environment.resolveRequiredPlaceholders(text));
    }
}
