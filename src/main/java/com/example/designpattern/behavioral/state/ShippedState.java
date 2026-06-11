package com.example.designpattern.behavioral.state;

public class ShippedState implements OrderState {
    @Override
    public String name() {
        return "SHIPPED";
    }

    @Override
    public void pay(OrderContext order) {
        throw new IllegalStateException("shipped order cannot be paid again");
    }

    @Override
    public void ship(OrderContext order) {
        throw new IllegalStateException("order has already been shipped");
    }

    @Override
    public void cancel(OrderContext order) {
        throw new IllegalStateException("shipped order cannot be cancelled");
    }
}
