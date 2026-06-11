package com.example.designpattern.structural.decorator;

import java.math.BigDecimal;

public interface ReceiptPrinter {
    String print(String orderNo, BigDecimal amount);
}
