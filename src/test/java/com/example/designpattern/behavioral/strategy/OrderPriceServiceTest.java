package com.example.designpattern.behavioral.strategy;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderPriceServiceTest {
    @Test
    void shouldApplyVipDiscount() {
        OrderPriceService service = new OrderPriceService(new VipDiscountStrategy());

        BigDecimal payableAmount = service.calculatePayableAmount(new BigDecimal("200.00"));

        assertEquals(new BigDecimal("180.00"), payableAmount);
    }

    @Test
    void shouldApplyFestivalDiscount() {
        OrderPriceService service = new OrderPriceService(new FestivalDiscountStrategy());

        BigDecimal payableAmount = service.calculatePayableAmount(new BigDecimal("200.00"));

        assertEquals(new BigDecimal("180.00"), payableAmount);
    }
}
