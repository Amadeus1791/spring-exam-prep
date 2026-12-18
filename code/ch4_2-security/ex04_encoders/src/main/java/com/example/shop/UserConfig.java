package com.example.shop;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class UserConfig {

    @Bean
    public UserDetailsService users() {
        String hash = new BCryptPasswordEncoder().encode("pw");
        UserDetails ann = User.withUsername("ann")
                .password("{bcrypt}" + hash).roles("CUSTOMER").build();
        UserDetails ben = User.withUsername("ben")
                .password("{noop}pw").roles("CUSTOMER").build();
        UserDetails cid = User.withUsername("cid")
                .password("pw").roles("CUSTOMER").build();
        return new InMemoryUserDetailsManager(ann, ben, cid);
    }
}
