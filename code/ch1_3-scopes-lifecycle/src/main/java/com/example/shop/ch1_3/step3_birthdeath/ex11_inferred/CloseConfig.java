package com.example.shop.ch1_3.step3_birthdeath.ex11_inferred;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class CloseConfig {

    @Bean
    public SupplierClient mainSupplier() {
        return new SupplierClient("A");
    }

    @Bean(destroyMethod = "")
    public SupplierClient spareSupplier() {
        return new SupplierClient("B");
    }
}
