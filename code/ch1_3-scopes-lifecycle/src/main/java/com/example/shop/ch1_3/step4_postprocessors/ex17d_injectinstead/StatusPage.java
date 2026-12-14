package com.example.shop.ch1_3.step4_postprocessors.ex17d_injectinstead;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

/**
 * Chapter 1.3, Step 4: Post processors.
 * Slide: "When do you use an Aware interface?": container objects come in as constructor parameters, no Aware needed.
 */
@Component
public class StatusPage {
    private final ApplicationContext context;
    private final Environment environment;
    private final ApplicationEventPublisher events;

    public StatusPage(ApplicationContext context, Environment environment, ApplicationEventPublisher events) {
        this.context = context;
        this.environment = environment;
        this.events = events;
    }

    public void print() {
        System.out.println("context: " + context.getClass().getSimpleName());
        System.out.println("environment: " + environment.getClass().getSimpleName());
        System.out.println("events go to the context: " + (events == context));
    }
}
