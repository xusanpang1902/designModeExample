package com.example.designpattern.behavioral.strategy;

import java.math.BigDecimal;

public class NoDiscountStrategy implements DiscountStrategy {
    @Override
    public BigDecimal discount(BigDecimal originalAmount) {
        return originalAmount;
    }
}
