package com.example.designpattern.structural.facade;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CheckoutFacadeTest {
    @Test
    void shouldCompleteCheckoutThroughSingleFacadeCall() {
        InventoryService inventoryService = new InventoryService();
        PaymentService paymentService = new PaymentService();
        ShipmentService shipmentService = new ShipmentService();
        CheckoutFacade facade = new CheckoutFacade(inventoryService, paymentService, shipmentService);

        CheckoutResult result = facade.checkout("Alice", "SKU-1001", 2, new BigDecimal("199.00"));

        assertEquals("PAY-Alice-1", result.paymentNo());
        assertEquals("SHIP-Alice-SKU-1001", result.shipmentNo());
        assertEquals(List.of("SKU-1001:2"), inventoryService.reservations());
        assertEquals(List.of(new BigDecimal("199.00")), paymentService.chargedAmounts());
        assertEquals(List.of("SHIP-Alice-SKU-1001"), shipmentService.shipments());
    }
}
