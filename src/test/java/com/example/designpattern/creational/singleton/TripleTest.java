package com.example.designpattern.creational.singleton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TripleTest {
    @Test
    void shouldReturnSameInstanceForSameId() {
        Triple first = Triple.getInstance(0);
        Triple second = Triple.getInstance(0);

        assertSame(first, second);
        assertEquals(0, first.getId());
    }

    @Test
    void shouldReturnDifferentInstancesForDifferentIds() {
        Triple first = Triple.getInstance(0);
        Triple second = Triple.getInstance(1);
        Triple third = Triple.getInstance(2);

        assertNotSame(first, second);
        assertNotSame(second, third);
        assertNotSame(first, third);
    }

    @Test
    void shouldRejectInvalidId() {
        assertThrows(IllegalArgumentException.class, () -> Triple.getInstance(-1));
        assertThrows(IllegalArgumentException.class, () -> Triple.getInstance(3));
    }
}
