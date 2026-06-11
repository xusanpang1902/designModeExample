package com.example.designpattern.creational.singleton;

public class Triple {
    private static final int INSTANCE_COUNT = 3;
    private static final Triple[] INSTANCES = new Triple[INSTANCE_COUNT];

    static {
        for (int id = 0; id < INSTANCE_COUNT; id++) {
            INSTANCES[id] = new Triple(id);
        }
    }

    private final int id;

    private Triple(int id) {
        this.id = id;
    }

    public static Triple getInstance(int id) {
        if (id < 0 || id >= INSTANCE_COUNT) {
            throw new IllegalArgumentException("id must be between 0 and " + (INSTANCE_COUNT - 1));
        }
        return INSTANCES[id];
    }

    public int getId() {
        return id;
    }
}
