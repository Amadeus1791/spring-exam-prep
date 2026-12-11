package com.example.shop.ch1_1.step2_beansin.ex08_scanoptions;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;
import org.springframework.stereotype.Repository;

@Configuration
@ComponentScan(basePackages = "com.example.shop.ch1_1.step2_beansin.ex08_scanoptions.shop",
               excludeFilters = @ComponentScan.Filter(type = FilterType.ANNOTATION, classes = Repository.class))
public class WithoutRepositories {
}
