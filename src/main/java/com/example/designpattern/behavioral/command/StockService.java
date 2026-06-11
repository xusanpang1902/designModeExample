package com.example.designpattern.behavioral.command;

import java.util.HashMap;
import java.util.Map;

public class StockService {
    private final Map<String, Integer> reservedStocks = new HashMap<>();

    public void reserve(String sku, int quantity) {
        reservedStocks.merge(sku, quantity, Integer::sum);
    }

    public void release(String sku, int quantity) {
        reservedStocks.merge(sku, -quantity, Integer::sum);
    }

    public int reservedQuantity(String sku) {
        return reservedStocks.getOrDefault(sku, 0);
    }
}
