package com.example.designpattern.creational.singleton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class AppConfigTest {
    @Test
    void shouldReturnSameInstance() {
        AppConfig first = AppConfig.getInstance();
        AppConfig second = AppConfig.getInstance();

        first.set("test.key", "test-value");

        assertSame(first, second);
        assertEquals("test-value", second.get("test.key"));
    }
}
