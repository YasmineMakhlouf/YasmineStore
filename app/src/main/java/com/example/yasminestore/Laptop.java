package com.example.yasminestore;

import java.io.Serializable;

public class Laptop implements Serializable {
    private String name, brand, description;
    private int imageResId;
    private double price;
    private float rating;

    public Laptop(String name, String brand, String description, int imageResId, double price, float rating) {
        this.name = name;
        this.brand = brand;
        this.description = description;
        this.imageResId = imageResId;
        this.price = price;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public String getDescription() {
        return description;
    }

    public int getImageResId() {
        return imageResId;
    }

    public double getPrice() {
        return price;
    }

    public float getRating() {
        return rating;
    }
}
