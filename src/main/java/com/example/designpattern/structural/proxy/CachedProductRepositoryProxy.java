package com.example.designpattern.structural.proxy;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class CachedProductRepositoryProxy implements ProductRepository {
    private final ProductRepository productRepository;
    private final Map<String, Product> cache = new HashMap<>();

    public CachedProductRepositoryProxy(ProductRepository productRepository) {
        this.productRepository = Objects.requireNonNull(productRepository);
    }

    @Override
    public Product findById(String id) {
        return cache.computeIfAbsent(id, productRepository::findById);
    }
}
