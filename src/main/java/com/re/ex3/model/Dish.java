package com.re.ex3.model;

public class Dish {
    private String name;
    private String category;

    public Dish() {
    }

    public Dish(String name, String category) {
        this.name = name;
        this.category = category;
    }

    // Getter và Setter (Bắt buộc để Spring map dữ liệu từ Form)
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