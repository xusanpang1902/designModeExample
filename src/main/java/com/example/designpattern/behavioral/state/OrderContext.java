package com.example.designpattern.behavioral.state;

import java.util.Objects;

public class OrderContext {
    private final String orderNo;
    private OrderState state = new PendingPaymentState();

    public OrderContext(String orderNo) {
        this.orderNo = Objects.requireNonNull(orderNo, "orderNo must not be null");
    }

    public String orderNo() {
        return orderNo;
    }

    public String stateName() {
        return state.name();
    }

    void changeState(OrderState state) {
        this.state = Objects.requireNonNull(state, "state must not be null");
    }

    public void pay() {
        state.pay(this);
    }

    public void ship() {
        state.ship(this);
    }

    public void cancel() {
        state.cancel(this);
    }
}
