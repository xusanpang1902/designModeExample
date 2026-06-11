package com.example.designpattern.creational.factorymethod;

public class FactoryMethodDemo {
    public static void main(String[] args) {
        DeliveryOrder order = new DeliveryOrder("D1001", "Shanghai");
        LogisticsFactory factory = new ColdChainLogisticsFactory();
        Logistics logistics = factory.createLogistics();

        System.out.println(logistics.deliver(order));
    }
}
