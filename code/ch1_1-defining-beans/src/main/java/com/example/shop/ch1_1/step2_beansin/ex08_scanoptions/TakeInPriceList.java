package com.example.shop.ch1_1.step2_beansin.ex08_scanoptions;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

import com.example.shop.ch1_1.step2_beansin.ex08_scanoptions.shop.PriceList;

@Configuration
@ComponentScan(basePackages = "com.example.shop.ch1_1.step2_beansin.ex08_scanoptions.shop",
               includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = PriceList.class))
public class TakeInPriceList {
}
