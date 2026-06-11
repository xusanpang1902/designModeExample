package com.example.designpattern.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class SmsNotifier implements OrderObserver {
    private final List<String> sentMessages = new ArrayList<>();

    @Override
    public void onStatusChanged(OrderEvent event) {
        sentMessages.add("SMS: order " + event.orderNo() + " changed to " + event.status());
    }

    public List<String> sentMessages() {
        return List.copyOf(sentMessages);
    }
}
