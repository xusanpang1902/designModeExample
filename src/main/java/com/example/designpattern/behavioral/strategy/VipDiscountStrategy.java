package com.example.designpattern.behavioral.strategy;

import java.math.BigDecimal;

public class VipDiscountStrategy implements DiscountStrategy {
    @Override
    public BigDecimal discount(BigDecimal originalAmount) {
        return originalAmount.multiply(new BigDecimal("0.90"));
    }
}
