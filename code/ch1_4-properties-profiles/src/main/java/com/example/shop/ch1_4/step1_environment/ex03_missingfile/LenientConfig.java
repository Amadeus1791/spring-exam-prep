package com.example.shop.ch1_4.step1_environment.ex03_missingfile;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource(value = "classpath:ch1_4/missing.properties", ignoreResourceNotFound = true)
public class LenientConfig {
}
