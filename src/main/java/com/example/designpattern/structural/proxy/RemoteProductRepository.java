package com.example.designpattern.structural.proxy;

import java.util.HashMap;
import java.util.Map;

public class RemoteProductRepository implements ProductRepository {
    private final Map<String, Product> products = new HashMap<>();
    private int queryCount;

    public RemoteProductRepository() {
        products.put("P-100", new Product("P-100", "Keyboard"));
        products.put("P-200", new Product("P-200", "Mouse"));
    }

    @Override
    public Product findById(String id) {
        queryCount++;
        return products.get(id);
    }

    public int queryCount() {
        return queryCount;
    }
}
