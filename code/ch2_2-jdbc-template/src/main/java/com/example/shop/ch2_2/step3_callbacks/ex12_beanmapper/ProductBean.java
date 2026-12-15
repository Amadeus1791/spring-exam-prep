package com.example.shop.ch2_2.step3_callbacks.ex12_beanmapper;

// A JavaBean: a constructor without parameters, getters and setters
public class ProductBean {

    private int id;
    private String name;
    private int unitPrice;
    private String note;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(int unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public String toString() {
        return "ProductBean[id=" + id + ", name=" + name + ", unitPrice=" + unitPrice + ", note=" + note + "]";
    }
}
