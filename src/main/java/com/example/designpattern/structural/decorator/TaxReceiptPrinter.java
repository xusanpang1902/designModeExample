package com.example.designpattern.structural.decorator;

import java.math.BigDecimal;

public class TaxReceiptPrinter extends ReceiptPrinterDecorator {
    public TaxReceiptPrinter(ReceiptPrinter receiptPrinter) {
        super(receiptPrinter);
    }

    @Override
    public String print(String orderNo, BigDecimal amount) {
        BigDecimal tax = amount.multiply(new BigDecimal("0.06"));
        return receiptPrinter.print(orderNo, amount) + " | tax=" + tax;
    }
}
