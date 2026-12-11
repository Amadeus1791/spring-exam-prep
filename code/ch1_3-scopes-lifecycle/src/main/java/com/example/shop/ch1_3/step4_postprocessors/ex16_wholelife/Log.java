package com.example.shop.ch1_3.step4_postprocessors.ex16_wholelife;

public class Log {

    private static int step;

    public static void line(String text) {
        step++;
        System.out.println(step + ". " + text);
    }
}
