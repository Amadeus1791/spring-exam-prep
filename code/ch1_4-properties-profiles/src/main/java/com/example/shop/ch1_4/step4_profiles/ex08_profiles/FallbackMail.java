package com.example.shop.ch1_4.step4_profiles.ex08_profiles;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("default")
public class FallbackMail {
}
