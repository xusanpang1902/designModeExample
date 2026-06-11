package com.example.designpattern.structural.adapter;

import java.math.BigDecimal;

public record PaymentRequest(String orderNo, String accountNo, BigDecimal amount) {
}
