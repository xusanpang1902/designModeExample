package com.example.designpattern.creational.builder;

import java.math.BigDecimal;

public class BuilderDemo {
    public static void main(String[] args) {
        Order order = Order.builder()
                .orderNo("O1001")
                .buyer("Alice")
                .addItem("Keyboard")
                .addItem("Mouse")
                .totalAmount(new BigDecimal("299.00"))
                .remark("Deliver on working days")
                .build();

        System.out.println(order.orderNo());
        System.out.println(order.items());
        System.out.println(order.totalAmount());
    }
}
