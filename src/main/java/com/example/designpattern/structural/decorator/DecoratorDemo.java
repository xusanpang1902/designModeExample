package com.example.designpattern.structural.decorator;

import java.math.BigDecimal;

public class DecoratorDemo {
    public static void main(String[] args) {
        ReceiptPrinter receiptPrinter = new CompanyStampReceiptPrinter(
                new TaxReceiptPrinter(new SimpleReceiptPrinter())
        );

        System.out.println(receiptPrinter.print("ORDER-1001", new BigDecimal("100.00")));
    }
}
