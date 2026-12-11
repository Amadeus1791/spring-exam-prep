package com.example.shop.ch1_4.step3_spel.ex06_spel;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Report {

    @Value("#{60 * 60 * 24}")
    private int secondsPerDay;

    @Value("#{'${shop.name}'.toUpperCase()}")
    private String loudName;

    @Value("#{priceService.vatPercent / 2}")
    private int halfVat;

    @Value("#{${shop.fee} > 3 ? 'high' : 'low'}")
    private String feeLevel;

    @Value("#{T(java.lang.Math).max(3, 7)}")
    private int bigger;

    @Value("#{systemProperties['shop.mode'] ?: 'normal'}")
    private String mode;

    public void print() {
        System.out.println("seconds per day: " + secondsPerDay);
        System.out.println("loud name:       " + loudName);
        System.out.println("half VAT:        " + halfVat);
        System.out.println("fee level:       " + feeLevel);
        System.out.println("bigger:          " + bigger);
        System.out.println("mode:            " + mode);
    }
}
