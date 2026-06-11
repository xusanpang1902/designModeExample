package com.example.designpattern.behavioral.state;

public interface OrderState {
    String name();

    void pay(OrderContext order);

    void ship(OrderContext order);

    void cancel(OrderContext order);
}
