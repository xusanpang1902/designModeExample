package com.example.designpattern.behavioral.strategy;

import java.math.BigDecimal;

public class StrategyDemo {
    public static void main(String[] args) {
        BigDecimal amount = new BigDecimal("200.00");

        OrderPriceService vipPriceService = new OrderPriceService(new VipDiscountStrategy());
        OrderPriceService festivalPriceService = new OrderPriceService(new FestivalDiscountStrategy());

        System.out.println(vipPriceService.calculatePayableAmount(amount));
        System.out.println(festivalPriceService.calculatePayableAmount(amount));
    }
}
