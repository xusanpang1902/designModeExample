package com.example.designpattern.behavioral.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class OrderPriceService {
    private final DiscountStrategy discountStrategy;

    public OrderPriceService(DiscountStrategy discountStrategy) {
        this.discountStrategy = Objects.requireNonNull(discountStrategy);
    }

    public BigDecimal calculatePayableAmount(BigDecimal originalAmount) {
        return discountStrategy.discount(originalAmount).setScale(2, RoundingMode.HALF_UP);
    }
}
