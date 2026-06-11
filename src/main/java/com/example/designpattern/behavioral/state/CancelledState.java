package com.example.designpattern.behavioral.state;

public class CancelledState implements OrderState {
    @Override
    public String name() {
        return "CANCELLED";
    }

    @Override
    public void pay(OrderContext order) {
        throw new IllegalStateException("cancelled order cannot be paid");
    }

    @Override
    public void ship(OrderContext order) {
        throw new IllegalStateException("cancelled order cannot be shipped");
    }

    @Override
    public void cancel(OrderContext order) {
        throw new IllegalStateException("order has already been cancelled");
    }
}
