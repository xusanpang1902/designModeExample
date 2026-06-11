package com.example.designpattern.structural.decorator;

import java.util.Objects;

public abstract class ReceiptPrinterDecorator implements ReceiptPrinter {
    protected final ReceiptPrinter receiptPrinter;

    protected ReceiptPrinterDecorator(ReceiptPrinter receiptPrinter) {
        this.receiptPrinter = Objects.requireNonNull(receiptPrinter);
    }
}
