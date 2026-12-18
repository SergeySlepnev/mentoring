package com.sspdev.patterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

public class Box implements OrderItem {

    private final List<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item) {
        items.add(item);
    }

    @Override
    public double getPrice() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getPrice();
        }
        return total;
    }
}