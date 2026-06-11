package com.example.designpattern.behavioral.state;

public class PaidState implements OrderState {
    @Override
    public String name() {
        return "PAID";
    }

    @Override
    public void pay(OrderContext order) {
        throw new IllegalStateException("order has already been paid");
    }

    @Override
    public void ship(OrderContext order) {
        order.changeState(new ShippedState());
    }

    @Override
    public void cancel(OrderContext order) {
        order.changeState(new CancelledState());
    }
}
