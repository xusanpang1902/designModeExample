package com.example.designpattern.creational.factorymethod;

public class ExpressLogistics implements Logistics {
    @Override
    public String deliver(DeliveryOrder order) {
        return "Express delivery for " + order.orderNo() + " to " + order.address();
    }
}
