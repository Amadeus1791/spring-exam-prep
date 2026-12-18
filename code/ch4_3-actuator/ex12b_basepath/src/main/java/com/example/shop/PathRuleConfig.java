package com.example.shop;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

// only in the run with -Dshop.rule=path
@Configuration
@ConditionalOnProperty(name = "shop.rule", havingValue = "path")
public class PathRuleConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.authorizeRequests()
                .antMatchers("/actuator/**").hasRole("OPS")
                .anyRequest().authenticated()
                .and().httpBasic();
    }
}
