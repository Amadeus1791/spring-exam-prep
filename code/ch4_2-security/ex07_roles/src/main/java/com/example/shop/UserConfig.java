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
        UserDetails ben = User.withUsername("ben").password("{noop}pw").roles("ADMIN").build();
        UserDetails cid = User.withUsername("cid").password("{noop}pw").authorities("ADMIN").build();
        return new InMemoryUserDetailsManager(ben, cid);
    }
}
