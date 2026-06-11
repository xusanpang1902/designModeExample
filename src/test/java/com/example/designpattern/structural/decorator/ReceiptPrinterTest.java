package com.example.designpattern.structural.decorator;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReceiptPrinterTest {
    @Test
    void shouldDecorateReceiptWithTaxAndStamp() {
        ReceiptPrinter receiptPrinter = new CompanyStampReceiptPrinter(
                new TaxReceiptPrinter(new SimpleReceiptPrinter())
        );

        String receipt = receiptPrinter.print("ORDER-1001", new BigDecimal("100.00"));

        assertEquals("Receipt[orderNo=ORDER-1001, amount=100.00] | tax=6.0000 | stamp=ACME", receipt);
    }
}
