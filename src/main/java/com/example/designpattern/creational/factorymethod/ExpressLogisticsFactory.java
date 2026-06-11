package com.example.designpattern.creational.factorymethod;

public class ExpressLogisticsFactory implements LogisticsFactory {
    @Override
    public Logistics createLogistics() {
        return new ExpressLogistics();
    }
}
