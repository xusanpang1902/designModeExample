package com.example.designpattern.structural.decorator;

import java.math.BigDecimal;

public class CompanyStampReceiptPrinter extends ReceiptPrinterDecorator {
    public CompanyStampReceiptPrinter(ReceiptPrinter receiptPrinter) {
        super(receiptPrinter);
    }

    @Override
    public String print(String orderNo, BigDecimal amount) {
        return receiptPrinter.print(orderNo, amount) + " | stamp=ACME";
    }
}
