package com.example.designpattern.structural.facade;

import java.math.BigDecimal;
import java.util.Objects;

public class CheckoutFacade {
    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final ShipmentService shipmentService;

    public CheckoutFacade(InventoryService inventoryService, PaymentService paymentService, ShipmentService shipmentService) {
        this.inventoryService = Objects.requireNonNull(inventoryService, "inventoryService must not be null");
        this.paymentService = Objects.requireNonNull(paymentService, "paymentService must not be null");
        this.shipmentService = Objects.requireNonNull(shipmentService, "shipmentService must not be null");
    }

    public CheckoutResult checkout(String buyer, String sku, int quantity, BigDecimal amount) {
        inventoryService.reserve(sku, quantity);
        String paymentNo = paymentService.charge(buyer, amount);
        String shipmentNo = shipmentService.createShipment(buyer, sku);
        return new CheckoutResult(paymentNo, shipmentNo);
    }
}
