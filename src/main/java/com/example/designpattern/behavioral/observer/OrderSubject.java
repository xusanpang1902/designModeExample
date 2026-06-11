package com.example.designpattern.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class OrderSubject {
    private final List<OrderObserver> observers = new ArrayList<>();

    public void register(OrderObserver observer) {
        observers.add(observer);
    }

    public void unregister(OrderObserver observer) {
        observers.remove(observer);
    }

    public void changeStatus(String orderNo, String status) {
        OrderEvent event = new OrderEvent(orderNo, status);
        for (OrderObserver observer : observers) {
            observer.onStatusChanged(event);
        }
    }
}
