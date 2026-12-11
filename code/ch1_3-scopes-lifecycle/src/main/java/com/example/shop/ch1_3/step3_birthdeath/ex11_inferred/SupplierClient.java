package com.example.shop.ch1_3.step3_birthdeath.ex11_inferred;

// A class from a library: no Spring annotation.
public class SupplierClient {

    private final String name;

    public SupplierClient(String name) {
        this.name = name;
    }

    public void close() {
        System.out.println("  SupplierClient " + name + ": close()");
    }
}
