package com.example.shop.ch1_1.step2_beansin.ex08_scanoptions;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"com.example.shop.ch1_1.step2_beansin.ex08_scanoptions.shop.mail",
                               "com.example.shop.ch1_1.step2_beansin.ex08_scanoptions.newsletter"})
public class TwoPackages {
}
