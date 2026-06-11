package com.example.designpattern.creational.factorymethod;

public class ColdChainLogistics implements Logistics {
    @Override
    public String deliver(DeliveryOrder order) {
        return "Cold-chain delivery for " + order.orderNo() + " to " + order.address();
    }
}
