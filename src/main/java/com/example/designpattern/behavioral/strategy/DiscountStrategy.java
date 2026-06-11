package com.example.designpattern.behavioral.strategy;

import java.math.BigDecimal;

public interface DiscountStrategy {
    BigDecimal discount(BigDecimal originalAmount);
}
