package com.example.designpattern.creational.factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class LogisticsFactoryTest {
    @Test
    void shouldCreateColdChainLogistics() {
        LogisticsFactory factory = new ColdChainLogisticsFactory();
        Logistics logistics = factory.createLogistics();

        String result = logistics.deliver(new DeliveryOrder("D1001", "Beijing"));

        assertTrue(result.startsWith("Cold-chain delivery"));
    }

    @Test
    void shouldCreateExpressLogistics() {
        LogisticsFactory factory = new ExpressLogisticsFactory();
        Logistics logistics = factory.createLogistics();

        String result = logistics.deliver(new DeliveryOrder("D1002", "Hangzhou"));

        assertTrue(result.startsWith("Express delivery"));
    }
}
