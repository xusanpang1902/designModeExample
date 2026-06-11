package com.example.designpattern.behavioral.observer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderSubjectTest {
    @Test
    void shouldNotifyRegisteredObservers() {
        OrderSubject subject = new OrderSubject();
        SmsNotifier smsNotifier = new SmsNotifier();
        InventoryNotifier inventoryNotifier = new InventoryNotifier();

        subject.register(smsNotifier);
        subject.register(inventoryNotifier);
        subject.changeStatus("O1001", "PAID");

        assertEquals(1, smsNotifier.sentMessages().size());
        assertEquals(1, inventoryNotifier.records().size());
    }

    @Test
    void shouldNotNotifyUnregisteredObserver() {
        OrderSubject subject = new OrderSubject();
        SmsNotifier smsNotifier = new SmsNotifier();

        subject.register(smsNotifier);
        subject.unregister(smsNotifier);
        subject.changeStatus("O1001", "PAID");

        assertTrue(smsNotifier.sentMessages().isEmpty());
    }
}
