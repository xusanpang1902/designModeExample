package com.example.designpattern.structural.proxy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CachedProductRepositoryProxyTest {
    @Test
    void shouldCacheProductQuery() {
        RemoteProductRepository remoteRepository = new RemoteProductRepository();
        ProductRepository repository = new CachedProductRepositoryProxy(remoteRepository);

        Product first = repository.findById("P-100");
        Product second = repository.findById("P-100");

        assertEquals(first, second);
        assertEquals(1, remoteRepository.queryCount());
    }
}
