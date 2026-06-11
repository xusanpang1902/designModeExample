package com.example.designpattern.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class InventoryNotifier implements OrderObserver {
    private final List<String> records = new ArrayList<>();

    @Override
    public void onStatusChanged(OrderEvent event) {
        if ("PAID".equals(event.status())) {
            records.add("Reserve inventory for " + event.orderNo());
        }
    }

    public List<String> records() {
        return List.copyOf(records);
    }
}
