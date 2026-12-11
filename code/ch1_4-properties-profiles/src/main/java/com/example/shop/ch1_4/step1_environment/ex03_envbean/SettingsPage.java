package com.example.shop.ch1_4.step1_environment.ex03_envbean;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

// Gets the Environment like any other bean and looks up keys when they are asked for.
@Component
public class SettingsPage {

    private final Environment env;

    public SettingsPage(Environment env) {
        this.env = env;
    }

    public String show(String key) {
        return key + " = " + env.getProperty(key);
    }
}
