package com.example.designpattern.behavioral.strategy;

import java.math.BigDecimal;

public class FestivalDiscountStrategy implements DiscountStrategy {
    @Override
    public BigDecimal discount(BigDecimal originalAmount) {
        if (originalAmount.compareTo(new BigDecimal("100.00")) >= 0) {
            return originalAmount.subtract(new BigDecimal("20.00"));
        }
        return originalAmount;
    }
}
