package com.example.shop.ch1_2.step1_handin.ex01_methodcall;

// Counts how often it is created.
public class Catalog {

    private static int created;

    public Catalog() {
        created++;
    }

    public static int created() {
        return created;
    }

    public static void reset() {
        created = 0;
    }
}
