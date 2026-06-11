package com.example.designpattern.creational.singleton;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class AppConfig {
    private final Map<String, String> values = new ConcurrentHashMap<>();

    private AppConfig() {
        values.put("app.name", "Design Pattern Demo");
        values.put("app.env", "local");
    }

    public static AppConfig getInstance() {
        return Holder.INSTANCE;
    }

    public String get(String key) {
        return values.get(key);
    }

    public void set(String key, String value) {
        values.put(key, value);
    }

    private static final class Holder {
        private static final AppConfig INSTANCE = new AppConfig();
    }
}
