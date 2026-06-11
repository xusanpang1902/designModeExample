package com.example.designpattern.structural.facade;

import java.math.BigDecimal;

public class FacadeDemo {
    public static void main(String[] args) {
        CheckoutFacade checkoutFacade = new CheckoutFacade(
                new InventoryService(),
                new PaymentService(),
                new ShipmentService()
        );

        CheckoutResult result = checkoutFacade.checkout("Alice", "SKU-1001", 2, new BigDecimal("199.00"));
        System.out.println(result);
    }
}
