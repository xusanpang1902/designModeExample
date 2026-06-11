package com.example.designpattern.structural.adapter;

import java.math.BigDecimal;

public class AdapterDemo {
    public static void main(String[] args) {
        PaymentGateway paymentGateway = new LegacyBankPaymentAdapter(new LegacyBankClient());
        PaymentResult result = paymentGateway.pay(new PaymentRequest("ORDER-1001", "ACCT-9", new BigDecimal("89.90")));

        System.out.println(result);
    }
}
