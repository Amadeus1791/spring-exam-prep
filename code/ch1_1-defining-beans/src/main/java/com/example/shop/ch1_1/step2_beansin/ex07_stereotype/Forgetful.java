package com.example.shop.ch1_1.step2_beansin.ex07_stereotype;

import org.springframework.stereotype.Component;

// No @Retention: the annotation is gone at runtime.
@Component
public @interface Forgetful {
}
