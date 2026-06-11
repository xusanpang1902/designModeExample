package com.example.designpattern.behavioral.observer;

public interface OrderObserver {
    void onStatusChanged(OrderEvent event);
}
