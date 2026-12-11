package com.example.shop.ch1_4.questions.q4_profiles;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("default")
public class FallbackMail {
}
