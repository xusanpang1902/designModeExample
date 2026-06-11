package com.example.designpattern.structural.adapter;

public class LegacyBankClient {
    public String charge(String accountNo, int amountInCents) {
        if (amountInCents <= 0) {
            throw new IllegalArgumentException("amountInCents must be positive");
        }
        return "BANK-" + accountNo + "-" + amountInCents;
    }
}
