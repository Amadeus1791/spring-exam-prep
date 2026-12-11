package com.example.shop.ch1_1.step2_beansin.ex08_scanoptions;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.example.shop.ch1_1.step2_beansin.ex08_scanoptions.shop.mail.MailService;

@Configuration
@ComponentScan(basePackageClasses = MailService.class)
public class ByClass {
}
