package com.example.designpattern.behavioral.command;

import java.util.Objects;

public class ReleaseStockCommand implements OrderCommand {
    private final StockService stockService;
    private final String sku;
    private final int quantity;

    public ReleaseStockCommand(StockService stockService, String sku, int quantity) {
        this.stockService = Objects.requireNonNull(stockService);
        this.sku = Objects.requireNonNull(sku);
        this.quantity = quantity;
    }

    @Override
    public void execute() {
        stockService.release(sku, quantity);
    }
}
