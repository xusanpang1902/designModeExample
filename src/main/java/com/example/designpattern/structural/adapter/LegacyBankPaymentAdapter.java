package com.example.designpattern.structural.adapter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class LegacyBankPaymentAdapter implements PaymentGateway {
    private final LegacyBankClient legacyBankClient;

    public LegacyBankPaymentAdapter(LegacyBankClient legacyBankClient) {
        this.legacyBankClient = Objects.requireNonNull(legacyBankClient);
    }

    @Override
    public PaymentResult pay(PaymentRequest request) {
        int amountInCents = request.amount()
                .multiply(new BigDecimal("100"))
                .setScale(0, RoundingMode.HALF_UP)
                .intValueExact();
        String transactionNo = legacyBankClient.charge(request.accountNo(), amountInCents);
        return new PaymentResult(true, transactionNo, "order " + request.orderNo() + " paid");
    }
}
