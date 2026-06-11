package com.example.designpattern.structural.decorator;

import java.math.BigDecimal;

public class SimpleReceiptPrinter implements ReceiptPrinter {
    @Override
    public String print(String orderNo, BigDecimal amount) {
        return "Receipt[orderNo=" + orderNo + ", amount=" + amount + "]";
    }
}
