package com.example.designpattern.creational.factorymethod;

public class ColdChainLogisticsFactory implements LogisticsFactory {
    @Override
    public Logistics createLogistics() {
        return new ColdChainLogistics();
    }
}
