package com.example.homework;

import java.io.Serializable;

public class Coffee implements Serializable {
    private String name;
    private String description;
    private int price;
    private int imageId;

    public Coffee(String name, String ingredients, int price, int imageId) {
        this.name = name;
        this.description = ingredients;
        this.price = price;
        this.imageId = imageId;
    }

    public String getName() {
        return name;
    }

    public String getIngredients() {
        return description;
    }

    public int getPrice() {
        return price;
    }

    public int getImageId() {
        return imageId;
    }

    public String toString() {
        return name + "\n" + description + "\n" + price;
    }
}
