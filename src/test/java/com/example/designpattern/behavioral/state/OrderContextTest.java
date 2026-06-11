package com.example.designpattern.behavioral.state;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderContextTest {
    @Test
    void shouldMoveFromPendingPaymentToShipped() {
        OrderContext order = new OrderContext("O1001");

        assertEquals("PENDING_PAYMENT", order.stateName());
        order.pay();
        assertEquals("PAID", order.stateName());
        order.ship();
        assertEquals("SHIPPED", order.stateName());
    }

    @Test
    void shouldRejectInvalidOperationForCurrentState() {
        OrderContext order = new OrderContext("O1002");

        assertThrows(IllegalStateException.class, order::ship);

        order.cancel();
        assertEquals("CANCELLED", order.stateName());
        assertThrows(IllegalStateException.class, order::pay);
    }
}
