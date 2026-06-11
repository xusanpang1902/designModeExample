package com.example.designpattern.behavioral.state;

public class PendingPaymentState implements OrderState {
    @Override
    public String name() {
        return "PENDING_PAYMENT";
    }

    @Override
    public void pay(OrderContext order) {
        order.changeState(new PaidState());
    }

    @Override
    public void ship(OrderContext order) {
        throw new IllegalStateException("order must be paid before shipping");
    }

    @Override
    public void cancel(OrderContext order) {
        order.changeState(new CancelledState());
    }
}
