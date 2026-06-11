package com.example.designpattern.structural.facade;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class PaymentService {
    private final List<BigDecimal> chargedAmounts = new ArrayList<>();

    public String charge(String buyer, BigDecimal amount) {
        chargedAmounts.add(amount);
        return "PAY-" + buyer + "-" + chargedAmounts.size();
    }

    public List<BigDecimal> chargedAmounts() {
        return List.copyOf(chargedAmounts);
    }
}
