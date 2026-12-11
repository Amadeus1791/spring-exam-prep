package com.example.shop.ch1_1.step4_split.ex11_import;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import({ShopConfig.class, PaymentConfig.class})
public class AppConfig {
}
