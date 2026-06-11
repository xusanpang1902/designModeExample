package com.example.designpattern.structural.adapter;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LegacyBankPaymentAdapterTest {
    @Test
    void shouldAdaptPaymentRequestToLegacyBankClient() {
        PaymentGateway paymentGateway = new LegacyBankPaymentAdapter(new LegacyBankClient());

        PaymentResult result = paymentGateway.pay(new PaymentRequest("ORDER-1001", "ACCT-9", new BigDecimal("89.90")));

        assertTrue(result.success());
        assertEquals("BANK-ACCT-9-8990", result.transactionNo());
        assertEquals("order ORDER-1001 paid", result.message());
    }
}
