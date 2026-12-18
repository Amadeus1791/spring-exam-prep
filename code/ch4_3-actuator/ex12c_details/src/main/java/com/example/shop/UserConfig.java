package com.example.shop;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class UserConfig {

    @Bean
    public UserDetailsService users() {
        UserDetails ann = User.withUsername("ann").password("{noop}pw").roles("CUSTOMER").build();
        UserDetails olga = User.withUsername("olga").password("{noop}pw").roles("OPS").build();
        return new InMemoryUserDetailsManager(ann, olga);
    }
}
