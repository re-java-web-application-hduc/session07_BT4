package com.ss07_01.bai1.model;

public class Dish {

    private String name;
    private String category;

    // Constructor rỗng (bắt buộc cho Spring)
    public Dish() {
    }

    // Constructor có tham số
    public Dish(String name, String category) {
        this.name = name;
        this.category = category;
    }

    // Getter & Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}