package com.example.designpattern.creational.builder;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderTest {
    @Test
    void shouldBuildOrder() {
        Order order = Order.builder()
                .orderNo("O1001")
                .buyer("Alice")
                .addItem("Keyboard")
                .totalAmount(new BigDecimal("199.00"))
                .build();

        assertEquals("O1001", order.orderNo());
        assertEquals("Alice", order.buyer());
        assertEquals(1, order.items().size());
        assertEquals(new BigDecimal("199.00"), order.totalAmount());
    }

    @Test
    void shouldRejectOrderWithoutItems() {
        Order.Builder builder = Order.builder()
                .orderNo("O1002")
                .buyer("Bob")
                .totalAmount(new BigDecimal("99.00"));

        assertThrows(IllegalStateException.class, builder::build);
    }
}
