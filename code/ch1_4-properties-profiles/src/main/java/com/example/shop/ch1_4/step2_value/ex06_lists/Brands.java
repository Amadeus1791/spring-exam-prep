package com.example.shop.ch1_4.step2_value.ex06_lists;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;

public class Brands {

    @Value("${shop.brands}")
    private String[] asArray;

    @Value("${shop.brands}")
    private List<String> asList;

    @Value("#{'${shop.brands}'.split(',')}")
    private List<String> splitBySpel;

    public void print() {
        System.out.println("  String[]:         " + asArray.length + " " + Arrays.toString(asArray));
        System.out.println("  List<String>:     " + asList.size() + " " + asList);
        System.out.println("  List, SpEL split: " + splitBySpel.size() + " " + splitBySpel);
    }
}
