package com.example.designpattern.structural.facade;

import java.util.ArrayList;
import java.util.List;

public class InventoryService {
    private final List<String> reservations = new ArrayList<>();

    public void reserve(String sku, int quantity) {
        reservations.add(sku + ":" + quantity);
    }

    public List<String> reservations() {
        return List.copyOf(reservations);
    }
}
