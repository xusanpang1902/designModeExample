package com.example.designpattern.structural.proxy;

public class ProxyDemo {
    public static void main(String[] args) {
        RemoteProductRepository remoteRepository = new RemoteProductRepository();
        ProductRepository repository = new CachedProductRepositoryProxy(remoteRepository);

        System.out.println(repository.findById("P-100"));
        System.out.println(repository.findById("P-100"));
        System.out.println("remote query count: " + remoteRepository.queryCount());
    }
}
