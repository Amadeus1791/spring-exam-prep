package com.example.shop.ch1_2.questions.q2_methodcall;

public class Catalog {

    private static int created;

    public Catalog() {
        created++;
    }

    public static int created() {
        return created;
    }
}
