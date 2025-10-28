package com.example.homework;

import java.util.ArrayList;
import java.util.List;

public class ItemsMockup {
    private List<Coffee> items = new ArrayList<>();

    public ItemsMockup() {
        items.add(new Coffee("Espresso", "Espresso", 15, R.drawable.espresso));
        items.add(new Coffee("Cappuccino", "A shot of espresso with a deep layer of steamed milk and foam", 20, R.drawable.cappu));
        items.add(new Coffee("Latte", "A shot of espresso with a layer of steamed milk and foam", 20, R.drawable.cappu));
        items.add(new Coffee("Americano", "Espresso with hot water", 18, R.drawable.americano));
        items.add(new Coffee("Macchiato", "Espresso with a small amount of foam", 20, R.drawable.macchiato));
        items.add(new Coffee("Mocha", "Espresso with chocolate syrup and steamed milk", 25, R.drawable.mocha));
    }

    public List<Coffee> getItems() {
        return items;
    }
}
