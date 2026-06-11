package com.example.designpattern.behavioral.state;

public class StateDemo {
    public static void main(String[] args) {
        OrderContext order = new OrderContext("O1001");
        System.out.println(order.stateName());

        order.pay();
        System.out.println(order.stateName());

        order.ship();
        System.out.println(order.stateName());
    }
}
