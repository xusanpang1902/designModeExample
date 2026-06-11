package com.example.designpattern.creational.singleton;

public class SingletonDemo {
    public static void main(String[] args) {
        AppConfig config = AppConfig.getInstance();
        config.set("feature.payment", "enabled");

        AppConfig sameConfig = AppConfig.getInstance();
        System.out.println(sameConfig.get("app.name"));
        System.out.println(sameConfig.get("feature.payment"));
        System.out.println(config == sameConfig);
    }
}
