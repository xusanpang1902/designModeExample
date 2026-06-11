package com.example.designpattern.behavioral.observer;

public class ObserverDemo {
    public static void main(String[] args) {
        OrderSubject orderSubject = new OrderSubject();
        SmsNotifier smsNotifier = new SmsNotifier();
        InventoryNotifier inventoryNotifier = new InventoryNotifier();

        orderSubject.register(smsNotifier);
        orderSubject.register(inventoryNotifier);
        orderSubject.changeStatus("O1001", "PAID");

        System.out.println(smsNotifier.sentMessages());
        System.out.println(inventoryNotifier.records());
    }
}
